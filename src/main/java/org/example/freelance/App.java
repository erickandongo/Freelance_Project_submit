package org.example.freelance;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.freelance.Models.Model;


public class App extends Application {
    @Override
    public void start(Stage stage) {
        Model.getInstance().getViewFactory().showLandingWindow();
    }
}
