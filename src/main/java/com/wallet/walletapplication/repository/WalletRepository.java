package com.wallet.walletapplication.repository;

import com.wallet.walletapplication.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
        Optional<Wallet> findBySecretPhrase(String secretPhrase);

        Optional<Wallet> findWalletById(Long id);


}
