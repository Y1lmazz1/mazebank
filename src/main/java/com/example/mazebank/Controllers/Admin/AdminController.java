package com.example.mazebank.Controllers.Admin;

import com.example.mazebank.Models.Model;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;


public class AdminController implements Initializable {
    public BorderPane admin_parent;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance().getViewsFactory().getAdminSelectedMenu().addListener((observableValue, oldval, newVal) ->{
            switch (newVal){
                case CLIENTS -> admin_parent.setCenter(Model.getInstance().getViewsFactory().getClientsView());
                case DEPOSIT ->  admin_parent.setCenter(Model.getInstance().getViewsFactory().getDepositView());
                default -> admin_parent.setCenter(Model.getInstance().getViewsFactory().getCreateClientView());

            }
        } );

    }
}
