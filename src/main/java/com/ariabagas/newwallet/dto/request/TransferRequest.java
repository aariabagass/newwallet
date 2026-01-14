package com.ariabagas.newwallet.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransferRequest {
    @NotNull private Long targetWalletId;
    @Positive private Double amount;
}