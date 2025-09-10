package com.wallet.walletapplication.controller;

import com.wallet.walletapplication.dto.CreateWalletRequest;
import com.wallet.walletapplication.model.Wallet;
import com.wallet.walletapplication.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/wallet")
    public ResponseEntity<Wallet> createWallet(@RequestBody CreateWalletRequest walletRequest){

        return new ResponseEntity<>(walletService.createWallet(walletRequest), HttpStatus.ACCEPTED);
    }


    //shouldn't the secret phrase and pin be inserted as parameters?
    // TODO This looks like a perfect time for a DTO, no?
    @GetMapping("/wallet/{id}")
    public Wallet getWalletById(@PathVariable Long id){
       // Never leave code broken when sleeping...
        return null;
    }
}
