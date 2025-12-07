package com.br.zender.zender_bank.controllers.admin;


import com.br.zender.zender_bank.dtos.transactions.responses.TransactionResponseDTO;
import com.br.zender.zender_bank.dtos.user.responses.UserResponseDTO;
import com.br.zender.zender_bank.services.admin.AdminService;
import com.br.zender.zender_bank.services.transactions.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/admin")
public class AdminControllerV1 {

    @Autowired
    private AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> listAllUser(){
        List<UserResponseDTO> users = this.adminService.listAllUsers();
        return ResponseEntity.ok().body(users);

    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable UUID id){
        return ResponseEntity.ok()
                .body(this.adminService.getUserById(id));
    }

    @GetMapping("/users/{id}/transactions")
    public ResponseEntity<List<TransactionResponseDTO>> listAllTransactionsByUser(@PathVariable UUID id){
        List<TransactionResponseDTO> transactions = this.adminService.listAllTransactionsByUser(id);
        return ResponseEntity.ok().body(transactions);
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionResponseDTO>> listAllTransactionsByUser(){
        List<TransactionResponseDTO> transactions = this.adminService.listAllTransactions();
        return ResponseEntity.ok().body(transactions);
    }

    @GetMapping("/transactions/{id}")
    public ResponseEntity<TransactionResponseDTO> getTransactionById(@PathVariable UUID id){
        return ResponseEntity.ok()
                .body(this.adminService.getTransactionById(id));
    }

    @PatchMapping("/users/{id}/promote")
    public ResponseEntity<Void> promoteUser(@PathVariable UUID id) throws Exception {
        adminService.promoteToAdmin(id);
        return ResponseEntity.ok().build();

    }









}
