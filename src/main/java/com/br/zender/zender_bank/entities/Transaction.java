package com.br.zender.zender_bank.entities;

import com.br.zender.zender_bank.entities.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "zender_transactions")
@Getter
@Setter
@NoArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private BigDecimal amount;

    @CreationTimestamp
    private Instant createdAt;

    @Enumerated
    private TransactionType transactionType;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private User receiver;


    private Transaction(
            BigDecimal amount,
            TransactionType type,
            User sender,
            User receiver) {
        this.amount = amount;
        this.transactionType = type;
        this.sender = sender;
        this.receiver = receiver;
    }

    public static Transaction withdraw(User sender, BigDecimal amount) {
        return new Transaction(amount, TransactionType.WITHDRAW, sender, null);
    }

    public static Transaction deposit(User receiver, BigDecimal amount) {
        return new Transaction(amount, TransactionType.DEPOSIT, null, receiver);
    }

    public static Transaction transfer(User sender, User receiver, BigDecimal amount) {
        return new Transaction(amount, TransactionType.TRANSFER, sender, receiver);
    }


}
