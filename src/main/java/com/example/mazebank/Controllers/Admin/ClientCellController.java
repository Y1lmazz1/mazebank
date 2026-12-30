package com.example.mazebank.Controllers.Admin;

import com.example.mazebank.Models.Client;
import com.example.mazebank.Models.Model;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientCellController implements Initializable {
    public Label fName_lbl;
    public Label lName_lbl;
    public Label pAddress_lbl;
    public Label ch_acc_lbl;
    public Label sv_acc_lbl;
    public Label date_lbl;
    public Button delete_btn;
    private final Client client;

    public ClientCellController(Client client) {
        this.client = client;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fName_lbl.setText(client.getFirstName());
        lName_lbl.setText(client.getLastName());
        pAddress_lbl.setText(client.getPayeeAddress());
        ch_acc_lbl.setText(client.getCheckingAccount() != null ? client.getCheckingAccount().getAccountNumber() : "-");
        sv_acc_lbl.setText(client.getSavingAccount() != null ? client.getSavingAccount().getAccountNumber() : "-");
        date_lbl.setText(client.getDate() != null ? client.getDate().toString() : "-");

        delete_btn.setOnAction(e -> {
            if (Model.getInstance().getDateBaseDriver().deleteClient(client.getPayeeAddress())) {
                Model.getInstance().refreshClientsList();
            }
        });
    }
}
