package com.example.mazebank.Controllers.Admin;

import com.example.mazebank.Models.Model;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.util.Random;
import java.util.ResourceBundle;

public class CreateClientController implements Initializable {
    public TextField fName_fld;
    public TextField lName_fld;
    public TextField password_fld;
    public CheckBox pAddress_box;
    public Label pAddress_lbl;
    public CheckBox ch_acc_box;
    public TextField ch_amount_fld;
    public CheckBox av_acc_box;
    public TextField sv_amount_fld;
    public Button create_client_btn;
    public Label error_lbl;

    private String payeeAddress = "";

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pAddress_box.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (Boolean.TRUE.equals(newVal)) {
                updateGeneratedPayeeAddress();
            } else {
                payeeAddress = "";
                pAddress_lbl.setText("");
            }
        });

        create_client_btn.setOnAction(e -> onCreateClient());
    }

    private void updateGeneratedPayeeAddress() {
        String f = fName_fld.getText() != null ? fName_fld.getText().trim().toLowerCase() : "user";
        String l = lName_fld.getText() != null ? lName_fld.getText().trim().toLowerCase() : "client";
        if (f.isEmpty()) f = "user";
        if (l.isEmpty()) l = "client";
        int num = 10 + new Random().nextInt(90);
        payeeAddress = "@" + f.charAt(0) + l + num;
        pAddress_lbl.setText(payeeAddress);
    }

    private void onCreateClient() {
        String fName = fName_fld.getText() != null ? fName_fld.getText().trim() : "";
        String lName = lName_fld.getText() != null ? lName_fld.getText().trim() : "";
        String password = password_fld.getText() != null ? password_fld.getText() : "";

        if (fName.isEmpty() || lName.isEmpty() || password.isEmpty()) {
            error_lbl.setStyle("-fx-text-fill: #DC2626;");
            error_lbl.setText("Ad, soyad ve sifre zorunludur.");
            return;
        }

        if (payeeAddress.isEmpty()) {
            updateGeneratedPayeeAddress();
            pAddress_box.setSelected(true);
        }

        double chBal = parseAmount(ch_acc_box.isSelected() ? ch_amount_fld.getText() : "0");
        double svBal = parseAmount(av_acc_box.isSelected() ? sv_amount_fld.getText() : "0");
        String chNum = generateAccountNumber();
        String svNum = generateAccountNumber();

        boolean created = Model.getInstance().getDateBaseDriver().addClient(
                fName, lName, payeeAddress, chNum, chBal, svNum, svBal, LocalDate.now().toString(), password
        );

        if (created) {
            Model.getInstance().refreshClientsList();
            error_lbl.setStyle("-fx-text-fill: #15803D;");
            error_lbl.setText("Musteri olusturuldu: " + payeeAddress);
            resetFields();
        } else {
            error_lbl.setStyle("-fx-text-fill: #DC2626;");
            error_lbl.setText("Musteri eklenemedi (adres zaten mevcut olabilir).");
        }
    }

    private double parseAmount(String txt) {
        if (txt == null || txt.trim().isEmpty()) return 0.0;
        try {
            return Math.max(0.0, Double.parseDouble(txt.trim()));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private String generateAccountNumber() {
        Random rnd = new Random();
        return "3201 " + (1000 + rnd.nextInt(9000));
    }

    private void resetFields() {
        fName_fld.clear();
        lName_fld.clear();
        password_fld.clear();
        ch_amount_fld.clear();
        sv_amount_fld.clear();
        pAddress_box.setSelected(false);
        ch_acc_box.setSelected(false);
        av_acc_box.setSelected(false);
        payeeAddress = "";
    }
}
