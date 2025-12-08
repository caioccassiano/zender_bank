package com.br.zender.zender_bank.services.transactions;

import com.br.zender.zender_bank.dtos.transactions.requests.DepositRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.requests.TransferRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.requests.WithdrawRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.responses.TransactionResponseDTO;
import com.br.zender.zender_bank.entities.Transaction;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.exceptions.InsufficientBalanceException;
import com.br.zender.zender_bank.exceptions.UserInactiveException;
import com.br.zender.zender_bank.exceptions.UserNotFound;
import com.br.zender.zender_bank.repositories.TransactionRepository;
import com.br.zender.zender_bank.services.users.UserService;
import com.br.zender.zender_bank.validators.UserValidator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;


@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserService userService;

    @Autowired
    UserValidator userValidator;

    @Transactional
    public TransactionResponseDTO withdraw(UUID userId,WithdrawRequestDTO request){
        User sender = this.userService.findUserById(userId);
        BigDecimal amount = request.amount();
        userValidator.validateUserHasEnoughBalance(sender, amount);
        BigDecimal newBalance = sender.getBalance().subtract(amount);
        sender.setBalance(newBalance);
        this.userService.save(sender);
        var transaction = Transaction.withdraw(sender, amount);

        this.transactionRepository.save(transaction);
        return toResponse(transaction);

    }

    @Transactional
    public TransactionResponseDTO deposit(DepositRequestDTO request){
        User receiver = this.userService.findUserById(request.receiver_id());
        userValidator.validateUserIsActive(receiver);
        receiver.setBalance(receiver.getBalance().add(request.amount()));
        this.userService.save(receiver);
        var transaction = Transaction.deposit(receiver, request.amount());
        this.transactionRepository.save(transaction);
        return toResponse(transaction);
    }

    @Transactional
    public TransactionResponseDTO transfer(UUID userId, TransferRequestDTO request){
        User sender = this.userService.findUserById(userId);
        User receiver = this.userService.findUserById(request.receiver());
        userValidator.validateUserIsActive(receiver);
        userValidator.validateUserHasEnoughBalance(sender,request.amount());
        sender.setBalance(sender.getBalance().subtract(request.amount()));
        receiver.setBalance(receiver.getBalance().add(request.amount()));

        var transaction = Transaction.transfer(sender, receiver, request.amount());
        this.transactionRepository.save(transaction);

        return toResponse(transaction);
    }


    // Mapper
    private TransactionResponseDTO toResponse(Transaction transaction) {
        UUID senderId = transaction.getSender() != null
                ? transaction.getSender().getId()
                : null;

        String senderName = transaction.getSender() != null
                ? transaction.getSender().getFirstName()
                : null;

        UUID receiverId = transaction.getReceiver() != null
                ? transaction.getReceiver().getId()
                : null;

        String receiverName = transaction.getReceiver() != null
                ? transaction.getReceiver().getFirstName()
                : null;

        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                senderId,
                senderName,
                receiverId,
                receiverName,
                transaction.getCreatedAt()
        );
    }


    public List<TransactionResponseDTO> listAllTransactions() {
        List<Transaction> transactions = this.transactionRepository.findAll();
        return transactions.stream()
                .map(this::toResponse)
                .toList();
    }

    public List<TransactionResponseDTO> listAllTransactionsByUserId(UUID userId) {
        List<Transaction> transactions = this.transactionRepository.
                findBySender_IdOrReceiver_Id(userId,userId);
        return transactions.stream()
                .map(this::toResponse)
                .toList();

    }

    public TransactionResponseDTO getTransactionById(UUID id){
        Transaction transaction = this.transactionRepository.findById(id).orElse(null);
        return toResponse(transaction);
    }


}
