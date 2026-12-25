package com.walletx.wallet.service;

import com.walletx.wallet.entity.Wallet;
import com.walletx.wallet.exception.WalletNotFoundException;
import com.walletx.wallet.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class WalletService {
    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        System.out.println("WalletService Bean Created");
        this.walletRepository = walletRepository;
    }

    public String getWalletStatus() {
        System.out.println("Wallet Service is Active");
        return "Wallet Service is Active";
    }

    public List<Wallet> getAllWallets() {
        System.out.println("getAllWallets called");
        List<Wallet> walletTableData = this.walletRepository.findAll();
        return walletTableData;
    }

    public Wallet getWalletById(Long walletId) {
        Wallet wallet = this.walletRepository.findById(walletId).orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + walletId));
        return wallet;
    }

    public Wallet createWallet(Wallet wallet) {
        return this.walletRepository.save(wallet);
    }

    @Transactional
    public Wallet updateWalletBalance(Long walletId, BigDecimal amount){
        Optional<Wallet> ifWalletExist = walletRepository.findById(walletId);

        if (ifWalletExist.isPresent()) {
            Wallet wallet = ifWalletExist.get();
            wallet.setBalance(amount);
            return wallet;
        }

        throw new IllegalArgumentException("Wallet not found: " + walletId);
    }

    @Transactional
    public void createTwoWallets() {
        System.out.println("this is createTwoWallets method");
        Wallet wallet1 = new Wallet();
        wallet1.setUserId(201L);
        wallet1.setBalance(BigDecimal.ZERO);
        wallet1.setCurrency("INR");
        wallet1.setStatus("ACTIVE");

        Wallet wallet2 = new Wallet();
        wallet2.setUserId(202L);
        wallet2.setBalance(BigDecimal.ZERO);
        wallet2.setCurrency("INR");
        wallet2.setStatus("ACTIVE");

        this.walletRepository.save(wallet1);
        this.walletRepository.save(wallet2);

        throw new RuntimeException("something wrong...checkonce");
    }
}
