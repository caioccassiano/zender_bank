package com.br.zender.zender_bank.services;

import com.br.zender.zender_bank.dtos.auth.AuthenticationDTO;
import com.br.zender.zender_bank.dtos.auth.AuthenticationResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.infra.security.TokenService;
import com.br.zender.zender_bank.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;

    public AuthenticationResponseDTO login (AuthenticationDTO authenticationDTO) throws Exception {
        var usernamePassword = new UsernamePasswordAuthenticationToken(
                authenticationDTO.email(), authenticationDTO.password());
        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((User) auth.getPrincipal());

        return new AuthenticationResponseDTO(token);

    }




}
