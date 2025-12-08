package com.br.zender.zender_bank.controllers.transactions;


import com.br.zender.zender_bank.dtos.transactions.requests.DepositRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.requests.GetUserTransactionsDTO;
import com.br.zender.zender_bank.dtos.transactions.requests.TransferRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.requests.WithdrawRequestDTO;
import com.br.zender.zender_bank.dtos.transactions.responses.TransactionResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.services.transactions.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionsControllerV1 {

    @Autowired
    private TransactionService transactionService;


    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponseDTO> withdraw(@RequestBody WithdrawRequestDTO withdrawRequestDTO,
                                                           @AuthenticationPrincipal User user) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.withdraw(user.getId(),withdrawRequestDTO));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponseDTO> transfer(@AuthenticationPrincipal User user,
                                                           @RequestBody TransferRequestDTO transferRequestDTO) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.transfer(user.getId(), transferRequestDTO));
    }

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponseDTO> deposit(@RequestBody DepositRequestDTO depositRequestDTO) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.deposit(depositRequestDTO));
    }

    @PostMapping("/my-transactions")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactionsByUser
            (@RequestBody GetUserTransactionsDTO getUserTransactionsDTO)
            throws Exception {
        List<TransactionResponseDTO> transactions =
                this.transactionService.listAllTransactionsByUserId(getUserTransactionsDTO.userId());
        return ResponseEntity.status(HttpStatus.OK).body(transactions);
    }


}
