package com.walletx.transaction.controller;

import com.walletx.transaction.dto.WalletResponse;
import com.walletx.transaction.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/wallet/{walletId}")
    public WalletResponse getWalletDetailsWithId(@PathVariable("walletId") Long walletId) {
        return this.transactionService.getWalletDetails(walletId);
    }
}
