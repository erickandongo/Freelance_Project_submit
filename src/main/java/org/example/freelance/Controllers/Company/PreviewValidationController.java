package org.example.freelance.Controllers.Company;


import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class PreviewValidationController {

    @FXML
    private Button approveAndPayButton;

    @FXML
    private Button submitRevisionButton;

    @FXML
    private TextArea revisionTextArea;

    @FXML
    private void initialize() {

        approveAndPayButton.setOnAction(e -> approveAndPay());

        submitRevisionButton.setOnAction(e -> submitRevision());
    }

    private void approveAndPay() {
        showInfo("Approved", "Deliverable approved.\nSecond installment payment triggered.");

        // TODO:
        // - update project status
        // - trigger payment logic
        // - navigate to dashboard
    }

    private void submitRevision() {
        String text = revisionTextArea.getText().trim();

        if (text.isEmpty()) {
            showError("Validation Error", "Revision message cannot be empty.");
            return;
        }

        showInfo("Revision Requested", "Revision request submitted successfully.");

        revisionTextArea.clear();

        // TODO:
        // - persist revision request
        // - notify supervisor
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

