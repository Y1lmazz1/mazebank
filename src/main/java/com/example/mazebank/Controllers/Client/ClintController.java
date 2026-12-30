package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Model;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class ClintController implements Initializable {

    @FXML
    private BorderPane client_parent;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance().getViewsFactory().getClientSelecetedMenuİtem().addListener((observableValue, oldVal, newVal) -> {
            if (newVal == null) return;
            switch (newVal) {
                case ACCOUNT -> client_parent.setCenter(Model.getInstance().getViewsFactory().getAccountView());
                case TRANSACTION -> client_parent.setCenter(Model.getInstance().getViewsFactory().getTransactionsView());
                case PROFILE -> client_parent.setCenter(Model.getInstance().getViewsFactory().getProfileView());
                default -> client_parent.setCenter(Model.getInstance().getViewsFactory().getDashboardViews());
            }
        });
    }
}
