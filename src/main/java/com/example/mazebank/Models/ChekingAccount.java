package com.example.mazebank.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class ChekingAccount extends Account {

    private final IntegerProperty transactionLimit;

    // Constructor
    public ChekingAccount(String owner, String accountNumber, double balance, int tlimit) {
        super(owner, accountNumber, balance);
        this.transactionLimit = new SimpleIntegerProperty(this, "transactionLimit", tlimit);
    }

    // Getter
    public int getTransactionLimit() {
        return transactionLimit.get();
    }

    // Setter
    public void setTransactionLimit(int tlimit) {
        this.transactionLimit.set(tlimit);
    }

    // Property getter
    public IntegerProperty transactionLimitProperty() {
        return transactionLimit;
    }
}
