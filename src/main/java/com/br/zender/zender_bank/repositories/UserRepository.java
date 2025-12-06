package com.br.zender.zender_bank.repositories;

import com.br.zender.zender_bank.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    UserDetails findByEmail(String email);
    Optional <User> findUserById(UUID id);
    Optional<User> findUserByEmail(String email);


}
