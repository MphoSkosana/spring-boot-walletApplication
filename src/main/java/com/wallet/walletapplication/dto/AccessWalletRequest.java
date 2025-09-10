package com.wallet.walletapplication.dto;

import lombok.*;

@Data
@Builder
public class AccessWalletRequest {
    String pin;
    String secretPhrase;
}
