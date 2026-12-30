package com.example.mazebank.Models;

import com.example.mazebank.Views.AccountType;
import com.example.mazebank.Views.ViewsFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Model {
    private static Model model;
    private final ViewsFactory viewsFactory;
    private final DatebaseDriver dateBaseDriver;
    private Client client;
    private boolean clientLoginSuccesfullFlag;
    private boolean adminLoginSuccessFlag;
    private AccountType loginAccountType = AccountType.CLIENT;
    private final ObservableList<Transaction> latestTransactions = FXCollections.observableArrayList();
    private final ObservableList<Transaction> allTransactions = FXCollections.observableArrayList();
    private final ObservableList<Client> clients = FXCollections.observableArrayList();

    private Model() {
        this.viewsFactory = new ViewsFactory();
        this.dateBaseDriver = new DatebaseDriver();
        this.clientLoginSuccesfullFlag = false;
        this.adminLoginSuccessFlag = false;
        this.client = new Client("", "", "", null, null, null);
    }

    public static synchronized Model getInstance() {
        if (model == null) {
            model = new Model();
        }
        return model;
    }

    public ViewsFactory getViewsFactory() {
        return viewsFactory;
    }

    public DatebaseDriver getDateBaseDriver() {
        return dateBaseDriver;
    }

    public boolean getClientLoginSuccesfullFlag() {
        return this.clientLoginSuccesfullFlag;
    }

    public void setClientLoginSuccesfullFlag(boolean value) {
        this.clientLoginSuccesfullFlag = value;
    }

    public boolean getAdminLoginSuccessFlag() {
        return adminLoginSuccessFlag;
    }

    public void setAdminLoginSuccessFlag(boolean adminLoginSuccessFlag) {
        this.adminLoginSuccessFlag = adminLoginSuccessFlag;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public AccountType getLoginAccountType() {
        return loginAccountType;
    }

    public void setLoginAccountType(AccountType loginAccountType) {
        this.loginAccountType = loginAccountType;
    }

    public ObservableList<Transaction> getLatestTransactions() {
        return latestTransactions;
    }

    public ObservableList<Transaction> getAllTransactions() {
        return allTransactions;
    }

    public ObservableList<Client> getClients() {
        return clients;
    }

    public void evaluateClientCred(String pAddress, String password) {
        Client loaded = dateBaseDriver.getClientObject(pAddress, password);
        if (loaded != null) {
            this.client = loaded;
            this.clientLoginSuccesfullFlag = true;
            refreshClientTransactions();
        } else {
            this.clientLoginSuccesfullFlag = false;
        }
    }

    public void evaluateAdminCred(String username, String password) {
        this.adminLoginSuccessFlag = dateBaseDriver.isAdminValid(username, password);
        if (this.adminLoginSuccessFlag) {
            refreshClientsList();
        }
    }

    public void refreshClientTransactions() {
        if (client == null || client.getPayeeAddress() == null || client.getPayeeAddress().isBlank()) {
            return;
        }
        ObservableList<Transaction> loaded = dateBaseDriver.getTransactions(client.getPayeeAddress());
        allTransactions.setAll(loaded);
        latestTransactions.setAll(loaded.subList(0, Math.min(4, loaded.size())));
    }

    public void refreshClientBalances() {
        if (client == null || client.getPayeeAddress() == null) return;
        ObservableList<Client> matches = dateBaseDriver.searchClients(client.getPayeeAddress());
        for (Client c : matches) {
            if (c.getPayeeAddress().equals(client.getPayeeAddress())) {
                this.client.setCheckingAccount(c.getCheckingAccount());
                this.client.setSavingAccount(c.getSavingAccount());
                break;
            }
        }
    }

    public void refreshClientsList() {
        clients.setAll(dateBaseDriver.getAllClients());
    }

    public void logout() {
        this.clientLoginSuccesfullFlag = false;
        this.adminLoginSuccessFlag = false;
        this.client = new Client("", "", "", null, null, null);
        this.latestTransactions.clear();
        this.allTransactions.clear();
        this.viewsFactory.resetCachedViews();
    }
}
