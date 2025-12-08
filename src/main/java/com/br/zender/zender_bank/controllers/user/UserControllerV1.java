package com.br.zender.zender_bank.controllers.user;


import com.br.zender.zender_bank.dtos.user.requests.CreateUserDTO;
import com.br.zender.zender_bank.dtos.user.responses.CreateUserResponseDTO;
import com.br.zender.zender_bank.dtos.user.responses.UserResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.services.users.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserControllerV1 {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> createUser(@RequestBody CreateUserDTO createUserDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(createUserDTO));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok().body(userService.listUsers());
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getUserById(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(userService.getUserById(user.getId()));
    }
}



