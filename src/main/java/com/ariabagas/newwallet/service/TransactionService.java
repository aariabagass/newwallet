package com.ariabagas.newwallet.service;

import com.ariabagas.newwallet.entity.Transaction;
import com.ariabagas.newwallet.entity.User;
import com.ariabagas.newwallet.entity.Wallet;
import com.ariabagas.newwallet.repository.TransactionRepository;
import com.ariabagas.newwallet.repository.UserRepository;
import com.ariabagas.newwallet.repository.WalletRepository;
import com.ariabagas.newwallet.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public List<Transaction> getMyHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Wallet wallet = walletRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found"));

        return transactionRepository.findBySourceWalletOrTargetWalletOrderByCreatedAtDesc(wallet, wallet);
    }
}