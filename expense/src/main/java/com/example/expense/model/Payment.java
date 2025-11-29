package com.example.expense.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Expense
    @ManyToOne(fetch = FetchType.LAZY)            // recommended mapping (more flexible)
    @JoinColumn(name = "expense_id", nullable = false)
    @JsonBackReference
    private Expense expense;

    private Double amount;
    private String method; // CARD / UPI / WALLET / CASH
    private String currency; // INR / USD
    private String transactionId;
    private String status; // SUCCESS / FAILED

    private LocalDateTime paidAt;

    public Payment() {}

    public Payment(Expense expense, Double amount, String method, String currency, String transactionId, String status) {
        this.expense = expense;
        this.amount = amount;
        this.method = method;
        this.currency = currency;
        this.transactionId = transactionId;
        this.status = status;
        this.paidAt = LocalDateTime.now();
    }

    public Payment(Long id, Expense expense, Double amount, String method, String currency, String transactionId,
            String status, LocalDateTime paidAt) {
        this.id = id;
        this.expense = expense;
        this.amount = amount;
        this.method = method;
        this.currency = currency;
        this.transactionId = transactionId;
        this.status = status;
        this.paidAt = paidAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Expense getExpense() {
        return expense;
    }

    public void setExpense(Expense expense) {
        this.expense = expense;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    // getters and setters
    
}
