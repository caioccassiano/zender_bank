package com.br.zender.zender_bank.services.admin;

import com.br.zender.zender_bank.dtos.transactions.responses.TransactionResponseDTO;
import com.br.zender.zender_bank.dtos.user.responses.UserResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.entities.enums.UserRole;
import com.br.zender.zender_bank.services.transactions.TransactionService;
import com.br.zender.zender_bank.services.users.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AdminService{

    @Autowired
    UserService userService;

    @Autowired
    TransactionService transactionService;

    public List<UserResponseDTO> listAllUsers(){
        return userService.listUsers();
    }

    public UserResponseDTO getUserById(UUID id){
        return userService.getUserById(id);
    }

    public List<TransactionResponseDTO> listAllTransactions(){
        return transactionService.listAllTransactions();
    }

    public List<TransactionResponseDTO> listAllTransactionsByUser(UUID userId){
        return transactionService.listAllTransactionsByUserId(userId);
    }

    public TransactionResponseDTO getTransactionById(UUID id){
        return transactionService.getTransactionById(id);
    }

    public void promoteToAdmin(UUID id) throws Exception {
        User user = this.userService.findUserById(id);
        if(user.getRole() == UserRole.ADMIN){
            throw new Exception("User is already an Admin");
        }

        user.setRole(UserRole.ADMIN);

        userService.save(user);
    }



}
