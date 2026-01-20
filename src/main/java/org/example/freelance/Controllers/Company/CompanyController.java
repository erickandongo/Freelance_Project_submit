package org.example.freelance.Controllers.Company;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class CompanyController {

    // ====== TOP BAR BUTTON ======
    @FXML private Button btnLogout;

    // ====== NAVIGATION BUTTONS ======
    @FXML private Button btnDashboard;
    @FXML private Button btnCreateProject;
    @FXML private Button btnCreateProjectNav; // if you have two create buttons

    // ====== TABLE ======
    @FXML private TableView<?> table_activeproject;
    @FXML private TableColumn<?, ?> colActiveProject;

    // ====== INITIALIZE ======
    @FXML
    public void initialize() {
        // Safe initialization; table remains empty
        // Column is set, no crash
    }

    // ====== ACTION HANDLERS ======

    @FXML
    void handleLogout(ActionEvent event) {
        switchScene("/FXML/Login.fxml", "Login");
    }

    @FXML
    void handleDashboard(ActionEvent event) {
        // Already on dashboard — optional: reload current scene if needed
        switchScene("/FXML/Company/Company.fxml", "Company portal");
    }

    @FXML
    void handleCreateProject(ActionEvent event) {
        switchScene("/FXML/Company/CreateProject.fxml", "Create Project");
    }

    // ====== UTILITY METHOD ======
    private void switchScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) btnDashboard.getScene().getWindow(); // Get current stage
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
