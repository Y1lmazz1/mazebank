package com.example.mazebank.Views;

import com.example.mazebank.Controllers.Admin.ClientCellController;
import com.example.mazebank.Models.Client;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ClientCellFactory extends ListCell<Client> {
    @Override
    protected void updateItem(Client client, boolean empty) {
        super.updateItem(client, empty);
        if (empty || client == null) {
            setText(null);
            setGraphic(null);
        } else {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/Admin/ClientCell.fxml"));
                ClientCellController controller = new ClientCellController(client);
                fxmlLoader.setController(controller);
                AnchorPane root = fxmlLoader.load();
                setText(null);
                setGraphic(root);
            } catch (IOException e) {
                e.printStackTrace();
                setText("Hücre yüklenemedi...");
                setGraphic(null);
            }
        }
    }
}
