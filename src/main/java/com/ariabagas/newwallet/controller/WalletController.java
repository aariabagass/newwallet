package com.ariabagas.newwallet.controller;

import com.ariabagas.newwallet.dto.request.TopUpRequest;
import com.ariabagas.newwallet.dto.request.TransferRequest;
import com.ariabagas.newwallet.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/topup")
    public ResponseEntity<String> topUp(Principal principal, @Valid @RequestBody TopUpRequest request) {
        walletService.topUp(principal.getName(), request.getAmount());
        return ResponseEntity.ok("Top-up successful");
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(Principal principal, @Valid @RequestBody TopUpRequest request) {
        walletService.withdraw(principal.getName(), request.getAmount());
        return ResponseEntity.ok("Withdraw successful");
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(Principal principal, @Valid @RequestBody TransferRequest request) {
        walletService.transfer(principal.getName(), request.getTargetWalletId(), request.getAmount());
        return ResponseEntity.ok("Transfer successful");
    }
}