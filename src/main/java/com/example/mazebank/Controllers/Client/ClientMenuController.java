package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Views.ClientMenuOptions;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientMenuController implements Initializable {

    @FXML
    private Button dashboard_btn;

    @FXML
    private Button transaction_btn;

    @FXML
    private Button account_btn;

    @FXML
    private Button profile_btn;

    @FXML
    private Button logout_btn;

    @FXML
    private Button report_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addListeners();
    }

    public void addListeners() {
        dashboard_btn.setOnAction(event -> onDashboard());
        transaction_btn.setOnAction(event -> getTransaction());
        account_btn.setOnAction(event -> getAccount());
        profile_btn.setOnAction(event -> onProfile());
        logout_btn.setOnAction(event -> onLogout());
        report_btn.setOnAction(event -> onReport());
    }

    private void onDashboard() {
        Model.getInstance().getViewsFactory().getClientSelecetedMenuİtem().set(ClientMenuOptions.DASHBOARD);
    }

    private void getTransaction() {
        Model.getInstance().getViewsFactory().getClientSelecetedMenuİtem().set(ClientMenuOptions.TRANSACTION);
    }

    private void getAccount() {
        Model.getInstance().getViewsFactory().getClientSelecetedMenuİtem().set(ClientMenuOptions.ACCOUNT);
    }

    private void onProfile() {
        Model.getInstance().getViewsFactory().getClientSelecetedMenuİtem().set(ClientMenuOptions.PROFILE);
    }

    private void onLogout() {
        Stage stage = (Stage) logout_btn.getScene().getWindow();
        Model.getInstance().getViewsFactory().closeStage(stage);
        Model.getInstance().logout();
        Model.getInstance().getViewsFactory().showLoginWindow();
    }

    private void onReport() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Hata Bildirimi");
        alert.setHeaderText("MazeBank Destek");
        alert.setContentText("Geri bildiriminiz kaydedildi. Herhangi bir sorun icin destek@mazebank.local adresine yazabilirsiniz.");
        alert.showAndWait();
    }
}
