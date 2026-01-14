package com.ariabagas.newwallet.service;

import com.ariabagas.newwallet.entity.Transaction;
import com.ariabagas.newwallet.entity.TransactionType;
import com.ariabagas.newwallet.entity.User;
import com.ariabagas.newwallet.entity.Wallet;
import com.ariabagas.newwallet.repository.TransactionRepository;
import com.ariabagas.newwallet.repository.UserRepository;
import com.ariabagas.newwallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    private Wallet getWalletByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return walletRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    @Transactional
    public void topUp(String username, Double amount) {
        Wallet wallet = getWalletByUsername(username);
        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);

        saveTransaction(wallet, null, amount, TransactionType.TOP_UP);
    }

    @Transactional
    public void withdraw(String username, Double amount) {
        Wallet wallet = getWalletByUsername(username);
        if (wallet.getBalance() < amount) throw new RuntimeException("Insufficient balance");

        wallet.setBalance(wallet.getBalance() - amount);
        walletRepository.save(wallet);

        saveTransaction(wallet, null, amount, TransactionType.WITHDRAW);
    }

    @Transactional
    public void transfer(String username, Long targetWalletId, Double amount) {
        Wallet sourceWallet = getWalletByUsername(username);
        Wallet targetWallet = walletRepository.findById(targetWalletId)
                .orElseThrow(() -> new RuntimeException("Target wallet not found"));

        if (sourceWallet.getBalance() < amount) throw new RuntimeException("Insufficient balance");

        sourceWallet.setBalance(sourceWallet.getBalance() - amount);
        targetWallet.setBalance(targetWallet.getBalance() + amount);

        walletRepository.save(sourceWallet);
        walletRepository.save(targetWallet);

        saveTransaction(sourceWallet, targetWallet, amount, TransactionType.TRANSFER);
    }

    private void saveTransaction(Wallet source, Wallet target, Double amount, TransactionType type) {
        transactionRepository.save(Transaction.builder()
                .sourceWallet(source)
                .targetWallet(target)
                .amount(amount)
                .type(type)
                .createdAt(LocalDateTime.now())
                .build());
    }
}