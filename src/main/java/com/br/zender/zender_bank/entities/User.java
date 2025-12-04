package com.br.zender.zender_bank.entities;

import com.br.zender.zender_bank.entities.enums.UserRole;
import com.br.zender.zender_bank.entities.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity(name = "users")
@Table(name = "zender_users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String firstName;

    private String lastName;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @CreationTimestamp
    private Instant createdAt;


    public void ensureIsActive() throws Exception {
        if(this.status == UserStatus.INACTIVE){
            throw new Exception("User is not active");
        }
    }

    public void ensureUserHasEnoughBalance(BigDecimal amount) throws Exception {
        if(amount.compareTo(this.balance) >= 0){
            throw new Exception("Insufficient balance");
        }

    }

    public boolean isAdmin() {
        return this.role == UserRole.ADMIN;
    }

    public boolean isUser() {
        return this.role == UserRole.USER;
    }



}
