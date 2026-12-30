package com.example.mazebank.Models;

public abstract class Account {
    private String owner;
    private String accountNumber;
    private double amount;

    public Account(String owner, String accountNumber, double amount) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    // Getter & Setter
    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
