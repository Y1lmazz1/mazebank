package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.ChekingAccount;
import com.example.mazebank.Models.Client;
import com.example.mazebank.Models.Model;
import com.example.mazebank.Models.SavingsAccount;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AccountsController implements Initializable {
    public Label ch_acc_num;
    public Label ch_acc_lmt;
    public Label ch_acc_date;
    public Label ch_acc_bal;
    public Label sv_acc_num;
    public Label sv_acc_lmt;
    public Label sv_acc_date;
    public Label sv_acc_bal;
    public TextField amount_to_sv;
    public Button trans_to_sv_btn;
    public TextField amount_to_ch;
    public Button trans_to_ch_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        refreshAccounts();
        trans_to_sv_btn.setOnAction(e -> transfer(true));
        trans_to_ch_btn.setOnAction(e -> transfer(false));
    }

    private void refreshAccounts() {
        Model.getInstance().refreshClientBalances();
        Client client = Model.getInstance().getClient();
        if (client.getCheckingAccount() instanceof ChekingAccount ch) {
            ch_acc_num.setText(ch.getAccountNumber());
            ch_acc_lmt.setText(String.valueOf(ch.getTransactionLimit()));
            ch_acc_bal.setText(String.format("$%.2f", ch.getAmount()));
        }
        if (client.getSavingAccount() instanceof SavingsAccount sv) {
            sv_acc_num.setText(sv.getAccountNumber());
            sv_acc_lmt.setText(String.format("$%.2f", sv.getWithdrawalLimit()));
            sv_acc_bal.setText(String.format("$%.2f", sv.getAmount()));
        }
        String dateStr = client.getDate() != null ? client.getDate().toString() : "-";
        ch_acc_date.setText(dateStr);
        sv_acc_date.setText(dateStr);
    }

    private void transfer(boolean toSavings) {
        TextField fld = toSavings ? amount_to_sv : amount_to_ch;
        String text = fld.getText() != null ? fld.getText().trim() : "";
        double amount;
        try {
            amount = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            showAlert("Gecersiz Tutar", "Lutfen gecerli bir sayi giriniz.");
            return;
        }
        String pAddress = Model.getInstance().getClient().getPayeeAddress();
        boolean ok = Model.getInstance().getDateBaseDriver().transferBetweenAccounts(pAddress, toSavings, amount);
        if (ok) {
            fld.clear();
            refreshAccounts();
        } else {
            showAlert("Transfer Basarisiz", "Yetersiz bakiye veya gecersiz tutar.");
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
