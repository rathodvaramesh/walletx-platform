package com.walletx.wallet.learning;

import com.walletx.wallet.service.WalletService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BeanScopeDemo implements CommandLineRunner {

    private final ApplicationContext context;

    public BeanScopeDemo(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {

        WalletService wallet1 =
                context.getBean(WalletService.class);

        WalletService wallet2 =
                context.getBean(WalletService.class);

        System.out.println("Same object? " + (wallet1 == wallet2));
    }
}
