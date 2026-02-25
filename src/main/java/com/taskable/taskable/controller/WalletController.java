package com.taskable.taskable.controller;

import com.taskable.taskable.entity.User;
import com.taskable.taskable.repository.UserRepository;
import com.taskable.taskable.service.WalletService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    private final WalletService walletService;
    private final UserRepository userRepository;

    public WalletController(WalletService walletService, UserRepository userRepository) {
        this.walletService = walletService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{userId}")
    public double getWalletBalance(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return walletService.getBalance(user);
    }
}
