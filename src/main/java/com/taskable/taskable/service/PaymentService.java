package com.taskable.taskable.service;

import com.taskable.taskable.entity.*;
import com.taskable.taskable.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          WalletRepository walletRepository,
                          UserRepository userRepository,
                          TaskRepository taskRepository) {
        this.paymentRepository = paymentRepository;
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @Transactional
    public Payment payForTask(Long taskId,
                              Long taskerId,
                              Long helperId,
                              double amount) {

        // 1️⃣ Fetch task
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!"COMPLETED".equals(task.getStatus())) {
            throw new RuntimeException("Task is not completed yet");
        }

        // 2️⃣ Fetch users
        User tasker = userRepository.findById(taskerId)
                .orElseThrow(() -> new RuntimeException("Tasker not found"));

        User helper = userRepository.findById(helperId)
                .orElseThrow(() -> new RuntimeException("Helper not found"));

        // 3️⃣ Get or create wallets
        Wallet taskerWallet = walletRepository.findByUser(tasker)
                .orElseGet(() -> {
                    Wallet w = new Wallet();
                    w.setUser(tasker);
                    w.setBalance(0);
                    return walletRepository.save(w);
                });

        Wallet helperWallet = walletRepository.findByUser(helper)
                .orElseGet(() -> {
                    Wallet w = new Wallet();
                    w.setUser(helper);
                    w.setBalance(0);
                    return walletRepository.save(w);
                });

        // 4️⃣ Check balance
        if (taskerWallet.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance in tasker wallet");
        }

        // 5️⃣ Platform fee logic (10%)
        double platformFee = amount * 0.10;
        double helperAmount = amount - platformFee;

        // 6️⃣ Update wallet balances
        taskerWallet.setBalance(taskerWallet.getBalance() - amount);
        helperWallet.setBalance(helperWallet.getBalance() + helperAmount);

        walletRepository.save(taskerWallet);
        walletRepository.save(helperWallet);

        // 7️⃣ Save payment record
        Payment payment = new Payment();
        payment.setTask(task);
        payment.setTasker(tasker);
        payment.setHelper(helper);
        payment.setAmount(amount);
        payment.setPlatformFee(platformFee);
        payment.setHelperAmount(helperAmount);
        payment.setStatus("PAID");

        Payment savedPayment = paymentRepository.save(payment);
        if (task.isPaid()) {
            throw new RuntimeException("Task already paid");
        }

        // 8️⃣ Update task status
        task.setPaid(true);
        taskRepository.save(task);

        return savedPayment;
    }
}