package com.walletx.wallet.config;

import com.walletx.wallet.util.TransactionIdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WalletConfig {

    @Bean
    public TransactionIdGenerator transactionIdGenerator() {
        System.out.println("TransactionIdGenerator Bean Created");
        return new TransactionIdGenerator();
    }
}
