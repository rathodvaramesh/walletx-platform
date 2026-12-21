package com.walletx.wallet.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="wallets")
public class Wallet {
    public Wallet() {
        System.out.println("this is wallet class contractor");
    }

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private long userId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    private String currency;

    private String status;

    public Long getId() {
        return id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId =  userId;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
