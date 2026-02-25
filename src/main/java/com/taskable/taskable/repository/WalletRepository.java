package com.taskable.taskable.repository;

import com.taskable.taskable.entity.Wallet;
import com.taskable.taskable.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user);
}
