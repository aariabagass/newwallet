package com.ariabagas.newwallet.controller;

import com.ariabagas.newwallet.entity.Transaction;
import com.ariabagas.newwallet.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/history")
    public ResponseEntity<List<Transaction>> getHistory(Principal principal) {
        return ResponseEntity.ok(transactionService.getMyHistory(principal.getName()));
    }
}