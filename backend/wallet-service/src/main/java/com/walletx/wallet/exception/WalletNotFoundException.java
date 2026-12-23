package com.walletx.wallet.exception;

public class WalletNotFoundException extends RuntimeException {
    public WalletNotFoundException(String msg) {
        super(msg);
    }
}
