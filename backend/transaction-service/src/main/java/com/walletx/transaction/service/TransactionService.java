package com.walletx.transaction.service;

import com.walletx.transaction.client.WalletClient;
import com.walletx.transaction.dto.WalletResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    private final WalletClient walletClient;

    public TransactionService(WalletClient walletClient) {
        this.walletClient = walletClient;
    }

    @CircuitBreaker(name = "walletService")
    public WalletResponse getWalletDetails(Long walletId) {
        return this.walletClient.getWalletById(walletId);
    }
}
