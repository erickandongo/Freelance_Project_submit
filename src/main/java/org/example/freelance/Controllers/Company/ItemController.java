package org.example.freelance.Controllers.Company;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ItemController {

    @FXML
    private Label titleLabel;

    @FXML
    private Label idLabel;

    @FXML
    private Label paymentStatusLabel;

    @FXML
    private Label deadlineLabel;

    @FXML
    private Button viewDetailsButton;

    public void setTitle(String title) {
        titleLabel.setText(title);
    }

    public void setId(String id) {
        idLabel.setText("ID: " + id);
    }

    public void setPaymentStatus(String status) {
        paymentStatusLabel.setText(status);
    }

    public void setDeadline(String deadline) {
        deadlineLabel.setText(deadline);
    }
}

