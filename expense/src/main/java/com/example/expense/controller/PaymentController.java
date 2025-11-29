package com.example.expense.controller;

import com.example.expense.model.Payment;
import com.example.expense.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")   // Allow frontend access
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Dummy payment processing
    @PostMapping("/process/{expenseId}")
    public Payment processPayment(@PathVariable Long expenseId) {
        return paymentService.processPayment(expenseId);
    }
}
