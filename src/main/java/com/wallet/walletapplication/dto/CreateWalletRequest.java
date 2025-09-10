package com.wallet.walletapplication.dto;

import com.wallet.walletapplication.model.Wallet;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateWalletRequest {
    private String pin;

    public Wallet toWalletEntity(){
        return Wallet.builder()
                .secretPhrase(UUID.randomUUID().toString())
                .creationDate(LocalDateTime.now())
                .build();
    }
}
