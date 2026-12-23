package com.walletx.transaction.client;

import com.walletx.transaction.dto.WalletResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "wallet-service",
        url = "http://localhost:8082"
)
interface WalletClient {
    @GetMapping("/api/wallet/{walletId}")
    public WalletResponse getWalletById(@PathVariable("walletId") Long walletId);
}
