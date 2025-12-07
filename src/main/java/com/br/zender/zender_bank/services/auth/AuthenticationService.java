package com.br.zender.zender_bank.services.auth;

import com.br.zender.zender_bank.dtos.auth.AuthenticationDTO;
import com.br.zender.zender_bank.dtos.auth.AuthenticationResponseDTO;
import com.br.zender.zender_bank.dtos.auth.RegisterDTO;
import com.br.zender.zender_bank.dtos.user.requests.CreateUserDTO;
import com.br.zender.zender_bank.dtos.user.responses.CreateUserResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.entities.enums.UserRole;
import com.br.zender.zender_bank.infra.security.TokenService;
import com.br.zender.zender_bank.services.users.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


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


    public CreateUserResponseDTO signup(RegisterDTO registerDTO) throws Exception {
        var createUserDTO = new CreateUserDTO(
                registerDTO.firstName(),
                registerDTO.lastName(),
                registerDTO.email(),
                UserRole.USER,
                registerDTO.password(),
                BigDecimal.ZERO
        );
        return userService.createUser(createUserDTO);
    }




}
