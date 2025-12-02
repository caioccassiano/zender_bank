package com.br.zender.zender_bank.services;

import com.br.zender.zender_bank.dtos.user.requests.CreateUserDTO;
import com.br.zender.zender_bank.dtos.user.responses.CreateUserResponseDTO;
import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.entities.enums.UserStatus;
import com.br.zender.zender_bank.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public CreateUserResponseDTO createUser(CreateUserDTO createUserDTO) {
        var userEntity = new User();

        BeanUtils.copyProperties(createUserDTO, userEntity);

        userEntity.setStatus(UserStatus.ACTIVE);

        this.userRepository.save(userEntity);

        return new CreateUserResponseDTO(
                userEntity.getId(),
                userEntity.getFirstName(),
                userEntity.getLastName(),
                userEntity.getStatus()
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






}
