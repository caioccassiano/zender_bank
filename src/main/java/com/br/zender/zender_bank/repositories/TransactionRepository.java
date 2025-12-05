package com.br.zender.zender_bank.repositories;

import com.br.zender.zender_bank.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findBySender_IdOrReceiver_Id(UUID senderId, UUID receiverId);
}
