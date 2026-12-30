package com.example.mazebank.Views;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewsFactory {
    private AccountType loginAccountType;
    private AnchorPane dashboardViews;
    private AnchorPane transactionsView;
    private final ObjectProperty<ClientMenuOptions> clientSelecetedMenuİtem;
    private AnchorPane accountView;
    private AnchorPane profileView;

    private final ObjectProperty<AdminMenuOptions> adminSelectedMenu;
    private AnchorPane createClientView;
    private AnchorPane clientView;
    private AnchorPane depositView;

    public ViewsFactory() {
        this.loginAccountType = AccountType.CLIENT;
        this.clientSelecetedMenuİtem = new SimpleObjectProperty<>();
        this.adminSelectedMenu = new SimpleObjectProperty<>();
    }

    public AccountType getLoginAccountType() {
        return loginAccountType;
    }

    public void setLoginAccountType(AccountType loginAccountType) {
        this.loginAccountType = loginAccountType;
    }

    public ObjectProperty<ClientMenuOptions> getClientSelecetedMenuİtem() {
        return clientSelecetedMenuİtem;
    }

    public ObjectProperty<AdminMenuOptions> getAdminSelectedMenu() {
        return adminSelectedMenu;
    }

    public AnchorPane getDashboardViews() {
        if (dashboardViews == null) {
            try {
                dashboardViews = new FXMLLoader(getClass().getResource("/Fxml/Client/Dashboard.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dashboardViews;
    }

    public AnchorPane getTransactionsView() {
        if (transactionsView == null) {
            try {
                transactionsView = new FXMLLoader(getClass().getResource("/Fxml/Client/Transactions.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return transactionsView;
    }

    public AnchorPane getAccountView() {
        if (accountView == null) {
            try {
                accountView = new FXMLLoader(getClass().getResource("/Fxml/Client/Accounts.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return accountView;
    }

    public AnchorPane getProfileView() {
        if (profileView == null) {
            try {
                profileView = new FXMLLoader(getClass().getResource("/Fxml/Client/Profile.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return profileView;
    }

    public void showLoginWindow() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/Client/Login.fxml"));
            createStage(fxmlLoader);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showClientWindow() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/Client/Client.fxml"));
            createStage(fxmlLoader);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAdminWindow() {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/Admin/Admin.fxml"));
        createStage(fxmlLoader);
    }

    public AnchorPane getCreateClientView() {
        if (createClientView == null) {
            try {
                createClientView = new FXMLLoader(getClass().getResource("/Fxml/Admin/CrateClient.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return createClientView;
    }

    public AnchorPane getClientsView() {
        if (clientView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Admin/Clients.fxml"));
                clientView = loader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return clientView;
    }

    public AnchorPane getDepositView() {
        if (depositView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Admin/Deposit.fxml"));
                depositView = loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return depositView;
    }

    public void resetCachedViews() {
        this.dashboardViews = null;
        this.transactionsView = null;
        this.accountView = null;
        this.profileView = null;
        this.createClientView = null;
        this.clientView = null;
        this.depositView = null;
        this.clientSelecetedMenuİtem.set(ClientMenuOptions.DASHBOARD);
        this.adminSelectedMenu.set(AdminMenuOptions.CREATE_CLIENT);
    }

    private void createStage(FXMLLoader fxmlLoader) {
        try {
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("MazeBank");
            stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/İmages/icon.jpg"))));
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void closeStage(Stage stage) {
        if (stage != null) {
            stage.close();
        }
    }
}
