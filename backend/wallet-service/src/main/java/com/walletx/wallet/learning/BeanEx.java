package com.walletx.wallet.learning;

import com.walletx.wallet.util.TransactionIdGenerator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BeanEx implements CommandLineRunner {

    private final ApplicationContext context;

    public BeanEx(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        TransactionIdGenerator wallet1 =
                context.getBean(TransactionIdGenerator.class);

        TransactionIdGenerator wallet2 =
                context.getBean(TransactionIdGenerator.class);

        System.out.println("Same object for TransactionIdGenerator ? " + (wallet1 == wallet2));
        System.out.println("wallet1 Id ? " + wallet1.generateId());
        System.out.println("wallet2 Id ? " + wallet2.generateId());
    }

}
