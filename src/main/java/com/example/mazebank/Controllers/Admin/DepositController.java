package com.example.mazebank.Controllers.Admin;

import com.example.mazebank.Models.Client;
import com.example.mazebank.Models.Model;
import com.example.mazebank.Views.ClientCellFactory;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class DepositController implements Initializable {
    public TextField pAddress_btn;
    public Button search_btn;
    public ListView<Client> result_listview;
    public TextField amaount_fld;
    public Button deposit_btn;

    private Client selectedClient;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        result_listview.setCellFactory(e -> new ClientCellFactory());
        search_btn.setOnAction(e -> onSearch());
        deposit_btn.setOnAction(e -> onDeposit());
    }

    private void onSearch() {
        String query = pAddress_btn.getText() != null ? pAddress_btn.getText().trim() : "";
        ObservableList<Client> results = Model.getInstance().getDateBaseDriver().searchClients(query);
        result_listview.setItems(results);
        if (!results.isEmpty()) {
            selectedClient = results.get(0);
        } else {
            selectedClient = null;
        }
    }

    private void onDeposit() {
        Client target = result_listview.getSelectionModel().getSelectedItem();
        if (target == null) {
            target = selectedClient;
        }
        if (target == null) {
            showAlert("Musteri Secilmedi", "Once bir musteri arayip secin.");
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amaount_fld.getText().trim());
        } catch (Exception e) {
            showAlert("Gecersiz Tutar", "Lutfen gecerli bir tutar giriniz.");
            return;
        }
        if (Model.getInstance().getDateBaseDriver().depositSavings(target.getPayeeAddress(), amount)) {
            amaount_fld.clear();
            onSearch();
            showAlert("Basarili", String.format("$%.2f tutar %s hesabina yatirildi.", amount, target.getPayeeAddress()));
        } else {
            showAlert("Hata", "Para yatirma islemi basarisiz.");
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
