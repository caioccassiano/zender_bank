package com.br.zender.zender_bank.repositories;

import com.br.zender.zender_bank.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional <User> findUserByEmail(String email);
    Optional <User> findUserById(UUID id);


}
