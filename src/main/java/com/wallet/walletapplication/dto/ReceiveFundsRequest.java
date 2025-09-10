package com.wallet.walletapplication.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
public class ReceiveFundsRequest {
    String fromAddress;
    BigDecimal amount;
}
