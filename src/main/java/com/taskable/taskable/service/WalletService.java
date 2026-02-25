package com.taskable.taskable.service;

import com.taskable.taskable.entity.User;
import com.taskable.taskable.entity.Wallet;
import com.taskable.taskable.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    // get wallet or create if not exists
    public Wallet getOrCreateWallet(User user) {
        return walletRepository.findByUser(user)
                .orElseGet(() -> {
                    Wallet wallet = new Wallet();
                    wallet.setUser(user);
                    wallet.setBalance(0.0);
                    return walletRepository.save(wallet);
                });
    }

    // add money
    public void credit(User user, double amount) {
        Wallet wallet = getOrCreateWallet(user);
        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);
    }

    // deduct money
    public void debit(User user, double amount) {
        Wallet wallet = getOrCreateWallet(user);

        if (wallet.getBalance() < amount) {
            throw new RuntimeException("Insufficient wallet balance");
        }

        wallet.setBalance(wallet.getBalance() - amount);
        walletRepository.save(wallet);
    }
    public double getBalance(User user) {
        Wallet wallet = getOrCreateWallet(user);
        return wallet.getBalance();
    }

}
