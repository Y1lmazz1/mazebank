package com.example.mazebank.Models;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Client {
    private final StringProperty firstName = new SimpleStringProperty();
    private final StringProperty lastName = new SimpleStringProperty();
    private final StringProperty payeeAddress = new SimpleStringProperty();
    private final ObjectProperty<Account> checkingAccount = new SimpleObjectProperty<>();
    private final ObjectProperty<Account> savingAccount = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDate> date = new SimpleObjectProperty<>();

    public Client(String fName, String lName, String pAddress, Account cAccount, Account sAccount, LocalDate date) {
        this.firstName.set(fName);
        this.lastName.set(lName);
        this.payeeAddress.set(pAddress);
        this.checkingAccount.set(cAccount);
        this.savingAccount.set(sAccount);
        this.date.set(date);
    }

    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public StringProperty firstNameProperty() {
        return firstName;
    }

    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    public String getPayeeAddress() {
        return payeeAddress.get();
    }

    public void setPayeeAddress(String payeeAddress) {
        this.payeeAddress.set(payeeAddress);
    }

    public StringProperty payeeAddressProperty() {
        return payeeAddress;
    }

    public Account getCheckingAccount() {
        return checkingAccount.get();
    }

    public void setCheckingAccount(Account checkingAccount) {
        this.checkingAccount.set(checkingAccount);
    }

    public ObjectProperty<Account> checkingAccountProperty() {
        return checkingAccount;
    }

    public Account getSavingAccount() {
        return savingAccount.get();
    }

    public void setSavingAccount(Account savingAccount) {
        this.savingAccount.set(savingAccount);
    }

    public ObjectProperty<Account> savingAccountProperty() {
        return savingAccount;
    }

    public LocalDate getDate() {
        return date.get();
    }

    public void setDate(LocalDate date) {
        this.date.set(date);
    }

    public ObjectProperty<LocalDate> dateProperty() {
        return date;
    }
}
