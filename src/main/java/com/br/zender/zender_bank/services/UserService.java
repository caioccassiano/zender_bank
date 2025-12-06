package com.br.zender.zender_bank.services;

import com.br.zender.zender_bank.dtos.user.requests.CreateUserDTO;
import com.br.zender.zender_bank.dtos.user.responses.CreateUserResponseDTO;
import com.br.zender.zender_bank.dtos.user.responses.UserResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.entities.enums.UserStatus;
import com.br.zender.zender_bank.repositories.UserRepository;
import jdk.jshell.spi.ExecutionControl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CreateUserResponseDTO createUser(CreateUserDTO createUserDTO) throws Exception {
        if(this.userRepository.findUserByEmail(createUserDTO.email()).isPresent()){
            throw new Exception("User already exists");
        }

        var userEntity = new User();

        BeanUtils.copyProperties(createUserDTO, userEntity);

        String encryptedPassword = this.passwordEncoder.encode(createUserDTO.password());

        userEntity.setStatus(UserStatus.ACTIVE);
        userEntity.setBalance(BigDecimal.ZERO);
        userEntity.setPassword(encryptedPassword);

        this.userRepository.save(userEntity);

        return new CreateUserResponseDTO(
                userEntity.getId(),
                userEntity.getFirstName(),
                userEntity.getLastName(),
                userEntity.getRole(),
                userEntity.getStatus(),
                userEntity.getCreatedAt()
        );

    }

    public void validateTransaction(User sender, BigDecimal amount) throws Exception {
        if(sender.getBalance().compareTo(amount) <= 0) {
            throw new Exception("You don't have enough balance");
        }
    }



    public User findUserById(UUID id) {
        return this.userRepository.findById(id).orElse(null);
    }

    public void save(User user) {
        this.userRepository.save(user);
    }

    public List<UserResponseDTO> listUsers() {
        return this.userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getRole(),
                        user.getEmail(),
                        user.getStatus(),
                        user.getBalance(),
                        user.getCreatedAt()
                ))
                .toList();
    }

    public UserResponseDTO getUserById(UUID id) {
        User user = userRepository.findUserById(id)
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );
        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole(),
                user.getEmail(),
                user.getStatus(),
                user.getBalance(),
                user.getCreatedAt()
        );
    }









}
