package com.ariabagas.newwallet.repository;

import com.ariabagas.newwallet.entity.Transaction;
import com.ariabagas.newwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySourceWalletOrTargetWalletOrderByCreatedAtDesc(Wallet source, Wallet target);
}