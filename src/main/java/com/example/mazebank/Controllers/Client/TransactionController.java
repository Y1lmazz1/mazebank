package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Models.Transaction;
import com.example.mazebank.Views.TransactionCellFactory;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionController implements Initializable {
    public ListView<Transaction> transaction_litview;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance().refreshClientTransactions();
        transaction_litview.setItems(Model.getInstance().getAllTransactions());
        transaction_litview.setCellFactory(e -> new TransactionCellFactory());
    }
}
