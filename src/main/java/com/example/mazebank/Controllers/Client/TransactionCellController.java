package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Models.Transaction;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionCellController implements Initializable {
    private final Transaction transaction;
    public FontAwesomeIconView in_icon;
    public FontAwesomeIconView out_icon;
    public Label trans_date_lbl;
    public Label sender_lbl;
    public Label receiver_lbl;
    public Label amount_lbl;

    public TransactionCellController(Transaction transaction) {
        this.transaction = transaction;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        sender_lbl.setText(transaction.getSender());
        receiver_lbl.setText(transaction.getReceiver());
        trans_date_lbl.setText(transaction.getDate() != null ? transaction.getDate().toString() : "");
        amount_lbl.setText(String.format("%.2f", transaction.getAmount()));

        String myAddress = Model.getInstance().getClient().getPayeeAddress();
        boolean isIncoming = myAddress != null && myAddress.equalsIgnoreCase(transaction.getReceiver());
        if (isIncoming) {
            in_icon.setFill(Color.web("#15803D"));
            out_icon.setVisible(false);
            out_icon.setManaged(false);
        } else {
            out_icon.setFill(Color.web("#DC2626"));
            in_icon.setVisible(false);
            in_icon.setManaged(false);
        }
    }
}
