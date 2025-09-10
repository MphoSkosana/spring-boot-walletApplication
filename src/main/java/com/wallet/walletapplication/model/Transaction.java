package com.wallet.walletapplication.model;

import com.wallet.walletapplication.enums.TransactionStatus;
import com.wallet.walletapplication.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // TODO for security reasons we  want the txIDs to be unguessable -> (UUID would be best here)
    private Long id;

    //use of an enum class
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private BigDecimal amount;
    private String fromAddress;
    private String toAddress;
    private LocalDateTime timestamp =  LocalDateTime.now();

    //use of an enum class
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String txHash;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

}
