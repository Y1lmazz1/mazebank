package com.example.mazebank;

import com.example.mazebank.Models.Model;
import com.example.mazebank.Views.ViewsFactory;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage)  {

        Model.getInstance().getViewsFactory().showLoginWindow();
    }

    public static void main(String[] args) {
        launch();
    }
}
