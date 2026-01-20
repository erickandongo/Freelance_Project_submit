package org.example.freelance.Controllers.Company;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class CreateProjectController {

    @FXML private Button btnLogin;
    @FXML private Button btnDashboard;
    @FXML private Button btnCreateProjectNav;
    @FXML private Button btnCancel;
    @FXML private Button btnSubmit;

    @FXML
    void handleLogin(ActionEvent event) {
        switchScene("/FXML/Login.fxml", "Login");
    }

    @FXML
    void handleDashboard(ActionEvent event) {
        switchScene("/FXML/Company/Company.fxml", "Company Dashboard");
    }

    @FXML
    void handleCreateProject(ActionEvent event) {
        // Already on this scene
        new Alert(Alert.AlertType.INFORMATION, "Already on Create Project").show();
    }

    @FXML
    void handleCancel(ActionEvent event) {
        switchScene("/FXML/Company/Company.fxml", "Company Dashboard");
    }

    @FXML
    void handleSubmit(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Project submitted for approval (prototype)").show();
    }

    private void switchScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) btnCancel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
