package com.ariabagas.newwallet.repository;

import com.ariabagas.newwallet.entity.User;
import com.ariabagas.newwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user); // Untuk mengambil dompet milik user yang login
}