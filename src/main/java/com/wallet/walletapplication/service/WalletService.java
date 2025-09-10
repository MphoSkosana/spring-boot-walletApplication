package com.wallet.walletapplication.service;

import com.wallet.walletapplication.dto.AccessWalletRequest;
import com.wallet.walletapplication.dto.CreateWalletRequest;
import com.wallet.walletapplication.enums.TransactionStatus;
import com.wallet.walletapplication.enums.TransactionType;
import com.wallet.walletapplication.model.Transaction;
import com.wallet.walletapplication.model.Wallet;
import com.wallet.walletapplication.repository.TransactionRepository;
import com.wallet.walletapplication.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepo;
    private final TransactionRepository transactionRepo;

    //Spring security
    // TODO Make this a bean
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //create a new wallet with a generated secret phrase and a hashed pin
    public Wallet createWallet(CreateWalletRequest walletRequest){
        Wallet wallet = walletRequest.toWalletEntity();

        //Encode the pin
        String hashedPin = passwordEncoder.encode(walletRequest.getPin());
        wallet.setPinHash(hashedPin);

        return walletRepo.save(wallet);
    }

    /*Authenticate a user with the secret phrase and pin

    *find the wallet by the secret phrase, if it's present then test if the pins match
    * if the pins don't match, then return false
    * if the secret phrase does not exist, then just return false
     */
    public boolean accessWallet(String secretPhase, String pin){
        Optional<Wallet> walletOptional = walletRepo.findBySecretPhrase(secretPhase);
        if(walletOptional.isPresent()){
            Wallet wallet = walletOptional.get();

            //compare the pins
            return passwordEncoder.matches(pin, wallet.getPinHash());
        }
        return false;
    }

    //get by wallet id

    public Wallet getWalletById(Long id){
        Optional<Wallet>  walletOptional = walletRepo.findById(id);
        if(walletOptional.isPresent()){
            Wallet wallet = walletOptional.get();

            String secretPhrase = wallet.getSecretPhrase();

        }
        return null;
    }

    //Calculate the current balance of the wallet

    public BigDecimal getBalance(Long walletId){
        List<Transaction> transactions = transactionRepo.findByWalletId(walletId);

        BigDecimal balance = BigDecimal.ZERO;

        //Loop through the list of transactions, checking whether it's money received or sent
        // if it's received, then add to the balance, if sent, then subtract

        for(Transaction transact : transactions){
            if(TransactionType.RECEIVED.equals(transact.getType())){
                balance = balance.add(transact.getAmount());
            } else if (TransactionType.SENT.equals(transact.getType())) {
                balance = balance.subtract(transact.getAmount());
            }
        }
        return balance;
    }

    //save a transaction by simulating receiving funds

    public Transaction receiveFunds(Long walletId, BigDecimal amount, String fromAddress){
        Wallet wallet = walletRepo.findById(walletId)
                .orElseThrow(()-> new IllegalArgumentException("wallet not found"));

        Transaction transaction = new Transaction();
        transaction.setFromAddress(fromAddress);
        transaction.setAmount(amount);
        transaction.setWallet(wallet);
        transaction.setType(TransactionType.RECEIVED);
        transaction.setStatus(TransactionStatus.CONFIRMED); //assuming immediate payment
        transaction.setToAddress("my placeholder address");
        transaction.setTxHash(UUID.randomUUID().toString()); //transaction's hash text

        return transactionRepo.save(transaction);
    }

    //save a transaction by simulating sending funds

    public Transaction sendFunds(Long walletId, BigDecimal amount, String toAddress){
        Wallet wallet = walletRepo.findById(walletId)
                .orElseThrow(()-> new IllegalArgumentException("wallet not found"));

        if(getBalance(walletId).compareTo(amount)<0){
            throw new IllegalStateException("insufficient funds");
        }

        Transaction transaction = new Transaction();
        transaction.setFromAddress("my placeholder address");
        transaction.setAmount(amount);
        transaction.setWallet(wallet);
        transaction.setType(TransactionType.SENT);
        transaction.setStatus(TransactionStatus.PENDING); //in real app, it would be updated later
        transaction.setToAddress(toAddress);
        transaction.setTxHash(UUID.randomUUID().toString()); //transaction's hash text

        return transactionRepo.save(transaction);
    }
}
