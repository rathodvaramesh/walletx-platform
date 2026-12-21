package com.walletx.wallet.util;

import java.util.UUID;

public class TransactionIdGenerator {
    public String generateId() {
        return UUID.randomUUID().toString();
    }
}
