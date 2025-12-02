package com.br.zender.zender_bank.services;

import com.br.zender.zender_bank.dtos.transactions.requests.CreateTransactionRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.responses.DepositResponseDTO;
import com.br.zender.zender_bank.dtos.transactions.responses.TransferResponseDTO;
import com.br.zender.zender_bank.dtos.transactions.responses.WithdrawResponseDTO;
import com.br.zender.zender_bank.entities.Transaction;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.entities.enums.TransactionType;
import com.br.zender.zender_bank.repositories.TransactionRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserService userService;

    public Object save(CreateTransactionRequestDTO transaction) throws Exception {

        User sender = this.userService.findUserById(transaction.sender());
        User receiver = this.userService.findUserById(transaction.receiver());

        var newTransaction = new Transaction();
        newTransaction.setSender(sender);
        newTransaction.setAmount(transaction.amount());
        newTransaction.setTransactionType(transaction.transactionType());


        switch (transaction.transactionType()) {
            case WITHDRAW -> {
                WithdrawResponseDTO response =
                        this.withdraw(sender, transaction.amount());
                this.transactionRepository.save(newTransaction);
                return response;
            }

            case DEPOSIT -> {
                DepositResponseDTO response =
                        this.deposit(sender, transaction.amount());
                this.transactionRepository.save(newTransaction);
                return response;
            }

            case TRANSFER -> {
                newTransaction.setReceiver(receiver);
                TransferResponseDTO response =
                        this.transfer(sender, receiver, transaction.amount());
                this.transactionRepository.save(newTransaction);
                return response;

            }


        }


        throw  new Exception("Invalid transaction type");
    }

    public WithdrawResponseDTO withdraw(User sender, BigDecimal amount) throws Exception {
        sender.ensureUserCanWithdraw(amount);
        BigDecimal newBalance = sender.getBalance().subtract(amount);
        sender.setBalance(newBalance);
        this.userService.save(sender);
        return new WithdrawResponseDTO(
                sender.getId(),
                sender.getFirstName(),
                newBalance,
                LocalDateTime.now(),
                TransactionType.WITHDRAW
        );

    }


    public DepositResponseDTO deposit(User sender, @NotNull BigDecimal amount) throws Exception {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Amount must be greater than 0");
        }
        BigDecimal newBalance = sender.getBalance().add(amount);
        sender.setBalance(newBalance);
        this.userService.save(sender);
        return new DepositResponseDTO(
                sender.getId(),
                sender.getFirstName(),
                newBalance,
                LocalDateTime.now(),
                TransactionType.DEPOSIT
        );
    }

    public TransferResponseDTO transfer(User sender, User receiver, @NotNull BigDecimal amount) throws Exception {
        receiver.ensureIsActive();
        this.userService.validateTransaction(sender, amount);
        BigDecimal newBalanceSender = sender.getBalance().subtract(amount);
        sender.setBalance(newBalanceSender);
        this.userService.save(sender);
        BigDecimal newBalanceReceiver = receiver.getBalance().add(amount);
        receiver.setBalance(newBalanceReceiver);
        this.userService.save(receiver);
        return new TransferResponseDTO(
                sender.getId(),
                sender.getFirstName(),
                receiver.getId(),
                receiver.getFirstName(),
                amount,
                LocalDateTime.now(),
                TransactionType.TRANSFER
        );

    }

}
