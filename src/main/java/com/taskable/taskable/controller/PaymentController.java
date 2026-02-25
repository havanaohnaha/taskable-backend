package com.taskable.taskable.controller;

import com.taskable.taskable.dto.PaymentRequest;
import com.taskable.taskable.entity.Payment;
import com.taskable.taskable.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public Payment pay(@RequestBody PaymentRequest request) {
        return paymentService.payForTask(
                request.getTaskId(),
                request.getTaskerId(),
                request.getHelperId(),
                request.getAmount()
        );
    }
}