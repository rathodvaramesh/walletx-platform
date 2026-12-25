package com.walletx.wallet.controller;

import com.walletx.wallet.entity.Wallet;
import com.walletx.wallet.service.WalletService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping("/status")
    public String getStatusOfWallet() {
        return this.walletService.getWalletStatus();
    }

    @GetMapping("/")
    public List<Wallet> getAllWallet() {
        return this.walletService.getAllWallets();
    }

    @GetMapping("/{walletId}")
    public Wallet getWalletById(@PathVariable Long walletId) {
        return this.walletService.getWalletById(walletId);
    }

    @PostMapping("/create")
    public Wallet createWallet(@RequestBody Wallet wallet) {
        System.out.println("request body which i received: "+wallet);
        return this.walletService.createWallet(wallet);
    }

    @PostMapping("/transaction")
    public void checkTransactions() {
        this.walletService.createTwoWallets();
    }

    @PutMapping("/{walletId}/balance")
    public Wallet updateWalletBalance(@PathVariable Long walletId, @RequestParam BigDecimal amount){
        return this.walletService.updateWalletBalance(walletId, amount);
    }
}
