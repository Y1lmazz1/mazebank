package com.example.mazebank.Views;

import com.example.mazebank.Controllers.Client.TransactionCellController;
import com.example.mazebank.Models.Transaction;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class TransactionCellFactory extends ListCell<Transaction> {
    @Override
    protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);
        if (empty || transaction == null) {
            setText(null);
            setGraphic(null);
        } else {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/Client/TransactionCell.fxml"));
                TransactionCellController controller = new TransactionCellController(transaction);
                fxmlLoader.setController(controller);
                AnchorPane root = fxmlLoader.load();
                setText(null);
                setGraphic(root);
            } catch (IOException e) {
                e.printStackTrace();
                setText("Hata yükleniyor...");
                setGraphic(null);
            }
        }
    }
}
