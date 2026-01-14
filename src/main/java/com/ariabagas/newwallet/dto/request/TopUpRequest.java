package com.ariabagas.newwallet.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TopUpRequest {
    @Positive private Double amount;
}