package com.br.zender.zender_bank.controllers.authentication;


import com.br.zender.zender_bank.dtos.auth.AuthenticationDTO;
import com.br.zender.zender_bank.dtos.auth.RegisterDTO;
import com.br.zender.zender_bank.services.auth.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationControllerV1 {

    @Autowired
    AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO authenticationDTO) throws Exception {
        var responseDTO = authenticationService.login(authenticationDTO);
        return ResponseEntity.ok(responseDTO);

    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Valid RegisterDTO registerDTO) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authenticationService.signup(registerDTO));
    }

    @GetMapping("/debug-auth")
    public ResponseEntity<?> debugAuth(Authentication auth) {
        System.out.println(">>> AUTH NAME: " + auth.getName());
        System.out.println(">>> AUTHORITIES: " + auth.getAuthorities());
        return ResponseEntity.ok(auth.getAuthorities());
    }
}


