package com.example.expense.service;

import com.example.expense.model.Expense;
import com.example.expense.model.Payment;
import com.example.expense.repository.ExpenseRepository;
import com.example.expense.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PaymentService {

    @Autowired
    private ExpenseRepository expenseRepo;

    @Autowired
    private PaymentRepository paymentRepo;

    public Payment processPayment(Long expenseId) {

        // 1. Get Expense
        Expense expense = expenseRepo.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        // 2. Create a dummy transaction ID
        String transactionId = "TXN-" + System.currentTimeMillis();

        // 3. Create Payment object
        Payment payment = new Payment();
        payment.setExpense(expense);
        payment.setAmount(expense.getAmount());
        payment.setCurrency("INR");
        payment.setMethod("UPI");
        payment.setTransactionId(transactionId);
        payment.setStatus("SUCCESS");
        payment.setPaidAt(java.time.LocalDateTime.now());

        // 4. Mark expense as paid
        expense.setPaid(true);
        expenseRepo.save(expense);

        // 5. Save payment entry
        return paymentRepo.save(payment);
    }
}
