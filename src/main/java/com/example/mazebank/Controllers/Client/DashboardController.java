package com.example.mazebank.Controllers.Client;

import com.example.mazebank.Models.Client;
import com.example.mazebank.Models.Model;
import com.example.mazebank.Models.Transaction;
import com.example.mazebank.Views.TransactionCellFactory;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    public Text user_name;
    public Label login_date;
    public Label cheking_bal;
    public Label cheking_acc_num;
    public Label saving_bal;
    public Label saving_acc_num;
    public Label income_lbl;
    public Label expenses_lbl;
    public ListView<Transaction> transaction_listview;
    public TextField payee_fld;
    public TextField amoint_fld;
    public TextArea message_fld;
    public Button send_money_btn;
    public Label trans_status_lbl;

    // Interactive onboarding tour controls
    public Button help_tour_btn;
    public HBox tour_popup;
    public Label tour_step_lbl;
    public Button tour_next_btn;
    public Button tour_close_btn;
    public HBox accounts_box;
    public VBox send_money_box;

    private int tourStep = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        bindData();
        initTransactionsList();
        send_money_btn.setOnAction(event -> onSendMoney());
        initOnboardingTour();
    }

    private void bindData() {
        Client client = Model.getInstance().getClient();
        String fullName = (client.getFirstName() != null && !client.getFirstName().isBlank())
                ? client.getFirstName() + " " + client.getLastName()
                : "Kullanici";
        user_name.setText("Merhaba, " + fullName);
        login_date.setText("Bugun: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));

        refreshAccountLabels();
    }

    private void refreshAccountLabels() {
        Client client = Model.getInstance().getClient();
        if (client.getCheckingAccount() != null) {
            cheking_bal.setText(String.format("$%.2f", client.getCheckingAccount().getAmount()));
            cheking_acc_num.setText(client.getCheckingAccount().getAccountNumber());
        }
        if (client.getSavingAccount() != null) {
            saving_bal.setText(String.format("$%.2f", client.getSavingAccount().getAmount()));
            saving_acc_num.setText(client.getSavingAccount().getAccountNumber());
        }
        updateIncomeExpenseSummary();
    }

    private void initTransactionsList() {
        Model.getInstance().refreshClientTransactions();
        transaction_listview.setItems(Model.getInstance().getLatestTransactions());
        transaction_listview.setCellFactory(e -> new TransactionCellFactory());
    }

    private void updateIncomeExpenseSummary() {
        String myAddress = Model.getInstance().getClient().getPayeeAddress();
        double income = 0.0;
        double expenses = 0.0;
        for (Transaction t : Model.getInstance().getAllTransactions()) {
            if (myAddress != null && myAddress.equalsIgnoreCase(t.getReceiver())) {
                income += t.getAmount();
            } else if (myAddress != null && myAddress.equalsIgnoreCase(t.getSender())) {
                expenses += t.getAmount();
            }
        }
        income_lbl.setText(String.format("+$%.2f", income));
        expenses_lbl.setText(String.format("-$%.2f", expenses));
    }

    private void onSendMoney() {
        String receiver = payee_fld.getText() != null ? payee_fld.getText().trim() : "";
        String amountText = amoint_fld.getText() != null ? amoint_fld.getText().trim() : "";
        String message = message_fld.getText() != null ? message_fld.getText().trim() : "";

        if (receiver.isEmpty() || amountText.isEmpty()) {
            trans_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            trans_status_lbl.setText("Alici adresi ve tutar giriniz.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException e) {
            trans_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            trans_status_lbl.setText("Gecerli bir tutar giriniz.");
            return;
        }

        String sender = Model.getInstance().getClient().getPayeeAddress();
        boolean ok = Model.getInstance().getDateBaseDriver().sendMoney(sender, receiver, amount, message);
        if (ok) {
            Model.getInstance().refreshClientBalances();
            Model.getInstance().refreshClientTransactions();
            refreshAccountLabels();
            payee_fld.clear();
            amoint_fld.clear();
            message_fld.clear();
            trans_status_lbl.setStyle("-fx-text-fill: #15803D;");
            trans_status_lbl.setText("Transfer basarili!");
        } else {
            trans_status_lbl.setStyle("-fx-text-fill: #DC2626;");
            trans_status_lbl.setText("Yetersiz bakiye veya gecersiz islem.");
        }
    }

    private void initOnboardingTour() {
        help_tour_btn.setOnAction(e -> {
            tourStep = 1;
            showTourStep();
        });
        tour_next_btn.setOnAction(e -> {
            tourStep++;
            if (tourStep > 3) {
                closeTour();
            } else {
                showTourStep();
            }
        });
        tour_close_btn.setOnAction(e -> closeTour());
    }

    private void showTourStep() {
        tour_popup.setVisible(true);
        tour_popup.setManaged(true);
        clearHighlights();
        switch (tourStep) {
            case 1 -> {
                tour_step_lbl.setText("1/3 Hesaplariniz: Vadesiz (Checking) ve Birikim (Savings) bakiyelerinizi buradan takip edebilirsiniz.");
                accounts_box.setStyle("-fx-border-color: #1E5631; -fx-border-width: 2; -fx-border-radius: 14;");
                tour_next_btn.setText("Sonraki");
            }
            case 2 -> {
                tour_step_lbl.setText("2/3 Son Islemler: Gelen ve giden transferleriniz asagidaki listede otomatik guncellenir.");
                transaction_listview.setStyle("-fx-border-color: #1E5631; -fx-border-width: 2; -fx-border-radius: 10;");
                tour_next_btn.setText("Sonraki");
            }
            case 3 -> {
                tour_step_lbl.setText("3/3 Hizli Para Gonder: Alici adresi ve tutari yazip 'Para Gonder' dugmesine tiklayarak aninda transfer yapabilirsiniz.");
                send_money_box.setStyle("-fx-border-color: #1E5631; -fx-border-width: 2; -fx-border-radius: 14;");
                tour_next_btn.setText("Bitir");
            }
        }
    }

    private void closeTour() {
        tour_popup.setVisible(false);
        tour_popup.setManaged(false);
        clearHighlights();
    }

    private void clearHighlights() {
        accounts_box.setStyle("");
        transaction_listview.setStyle("");
        send_money_box.setStyle("");
    }
}
