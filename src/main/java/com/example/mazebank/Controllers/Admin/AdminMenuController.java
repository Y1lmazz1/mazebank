package com.example.mazebank.Controllers.Admin;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Views.AdminMenuOptions;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminMenuController implements Initializable {

    @FXML
    public Button create_client_btn;

    @FXML
    public Button clients_btn;

    @FXML
    public Button deposit_btn;

    @FXML
    public Button logout_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addListeners();
    }

    public void addListeners() {
        create_client_btn.setOnAction(event -> onCreateClient());
        clients_btn.setOnAction(event -> onClients());
        deposit_btn.setOnAction(event -> onDeposit());
        logout_btn.setOnAction(event -> onLogout());
    }

    public void onCreateClient() {
        Model.getInstance().getViewsFactory().getAdminSelectedMenu().set(AdminMenuOptions.CREATE_CLIENT);
    }

    public void onClients() {
        Model.getInstance().refreshClientsList();
        Model.getInstance().getViewsFactory().getAdminSelectedMenu().set(AdminMenuOptions.CLIENTS);
    }

    public void onDeposit() {
        Model.getInstance().getViewsFactory().getAdminSelectedMenu().set(AdminMenuOptions.DEPOSIT);
    }

    private void onLogout() {
        Stage stage = (Stage) logout_btn.getScene().getWindow();
        Model.getInstance().getViewsFactory().closeStage(stage);
        Model.getInstance().logout();
        Model.getInstance().getViewsFactory().showLoginWindow();
    }
}
