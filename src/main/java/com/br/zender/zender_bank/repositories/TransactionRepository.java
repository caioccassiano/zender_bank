package com.br.zender.zender_bank.repositories;

import com.br.zender.zender_bank.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
}
