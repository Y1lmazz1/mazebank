package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Client;
import com.example.mazebank.Models.Model;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

import java.net.URL;
import java.util.ResourceBundle;

public class ProfileController implements Initializable {
    public Label profile_name_lbl;
    public Label profile_address_lbl;
    public Label profile_date_lbl;
    public PasswordField new_password_fld;
    public PasswordField confirm_password_fld;
    public Label profile_status_lbl;
    public Button update_password_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Client client = Model.getInstance().getClient();
        profile_name_lbl.setText(client.getFirstName() + " " + client.getLastName());
        profile_address_lbl.setText(client.getPayeeAddress());
        profile_date_lbl.setText(client.getDate() != null ? client.getDate().toString() : "-");

        update_password_btn.setOnAction(e -> onUpdatePassword());
    }

    private void onUpdatePassword() {
        String p1 = new_password_fld.getText() != null ? new_password_fld.getText() : "";
        String p2 = confirm_password_fld.getText() != null ? confirm_password_fld.getText() : "";

        if (p1.isEmpty() || p2.isEmpty()) {
            profile_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            profile_status_lbl.setText("Tum alanlari doldurun.");
            return;
        }
        if (!p1.equals(p2)) {
            profile_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            profile_status_lbl.setText("Sifreler eslesmiyor.");
            return;
        }

        String pAddress = Model.getInstance().getClient().getPayeeAddress();
        boolean updated = Model.getInstance().getDateBaseDriver().updatePassword(pAddress, p1);
        if (updated) {
            new_password_fld.clear();
            confirm_password_fld.clear();
            profile_status_lbl.setStyle("-fx-text-fill: #15803D;");
            profile_status_lbl.setText("Sifre basariyla guncellendi!");
        } else {
            profile_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            profile_status_lbl.setText("Sifre guncellenemedi.");
        }
    }
}
