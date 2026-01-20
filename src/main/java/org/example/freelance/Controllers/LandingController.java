package org.example.freelance.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.scene.layout.Pane;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

public class LandingController {

    @FXML
    private Pane rootPane; // Root pane of the landing page

    @FXML
    private Button getStartedButton; // Get Started button

    @FXML
    private Text realResultsText; // The Text node with gradient style

    @FXML
    private Text realProjectsText; // Optional: "Real Projects." Text
    @FXML
    private Text realExperienceText; // Optional: "Real Experience." Text

    /**
     * This method is automatically called after the FXML has been loaded.
     * Use it to initialize dynamic behavior or event handlers.
     */
    @FXML
    public void initialize() {
        // Handle the Get Started button click
        getStartedButton.setOnAction(this::handleGetStarted);

        // Optional: initialize animations for Text nodes
        // e.g., fade-in or scale effects for landing page texts
    }

    /**
     * Handles the "Get Started" button click.
     * Currently navigates to the Login page.
     */
    private void handleGetStarted(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Login.fxml"));
            Scene loginScene = new Scene(loader.load());

            Stage stage = (Stage) getStartedButton.getScene().getWindow();
            stage.setScene(loginScene);
            stage.setTitle("Login - Student Freelance Platform");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to load Login page.");
        }
    }
}
