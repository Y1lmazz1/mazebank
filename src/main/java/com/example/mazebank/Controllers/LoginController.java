package com.example.mazebank.Controllers;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Views.AccountType;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private ChoiceBox<AccountType> acc_selector;

    @FXML
    private Label error_lbl;

    @FXML
    private Label payee_address_lbl;

    @FXML
    private TextField payee_address_fld;

    @FXML
    private PasswordField password_fld;

    @FXML
    private Button login_btn;

    @FXML
    public void initialize() {
        acc_selector.getItems().addAll(AccountType.CLIENT, AccountType.ADMIN);
        acc_selector.setValue(Model.getInstance().getViewsFactory().getLoginAccountType());
        updatePromptLabels();

        acc_selector.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Model.getInstance().getViewsFactory().setLoginAccountType(newVal);
                updatePromptLabels();
            }
        });

        login_btn.setOnAction(event -> onLogin());
        password_fld.setOnAction(event -> onLogin());
    }

    private void updatePromptLabels() {
        if (acc_selector.getValue() == AccountType.ADMIN) {
            payee_address_lbl.setText("Admin Kullanici Adi:");
            payee_address_fld.setPromptText("admin");
        } else {
            payee_address_lbl.setText("E-posta / Payee Adresi:");
            payee_address_fld.setPromptText("ahmet@example.com");
        }
        error_lbl.setText("");
    }

    private void onLogin() {
        AccountType accountType = acc_selector.getValue();
        String payeeAddress = payee_address_fld.getText() != null ? payee_address_fld.getText().trim() : "";
        String password = password_fld.getText() != null ? password_fld.getText() : "";

        if (payeeAddress.isEmpty() || password.isEmpty()) {
            error_lbl.setText("Tum alanlari doldurun.");
            return;
        }

        Stage stage = (Stage) error_lbl.getScene().getWindow();

        if (accountType == AccountType.CLIENT) {
            Model.getInstance().evaluateClientCred(payeeAddress, password);
            if (Model.getInstance().getClientLoginSuccesfullFlag()) {
                Model.getInstance().getViewsFactory().closeStage(stage);
                Model.getInstance().getViewsFactory().showClientWindow();
            } else {
                error_lbl.setText("Hatali adres veya sifre.");
            }
        } else if (accountType == AccountType.ADMIN) {
            Model.getInstance().evaluateAdminCred(payeeAddress, password);
            if (Model.getInstance().getAdminLoginSuccessFlag()) {
                Model.getInstance().getViewsFactory().closeStage(stage);
                Model.getInstance().getViewsFactory().showAdminWindow();
            } else {
                error_lbl.setText("Hatali admin kullanici adi veya sifre.");
            }
        }
    }
}
