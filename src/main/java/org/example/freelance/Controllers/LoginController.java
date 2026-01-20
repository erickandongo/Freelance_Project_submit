package org.example.freelance.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.freelance.Models.Model;
import org.example.freelance.Service.AuthService;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public TextField email_address_fld;
    public TextField password_fld;

    @FXML
    private ChoiceBox acc_selector;

    public Button login_btn;
    public Hyperlink singup_link;
    public Label error_lbl;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        login_btn.setOnAction(actionEvent -> handle_login());

        acc_selector.getItems().addAll(
                "Student",
                "Client",
                "Supervisor",
                "Student",
                "Admin"
        );

        acc_selector.setValue("Student");
    }

    @FXML
    private void handle_login() {

        // Get the selected account type
        String selectedAccount = acc_selector.getValue() != null ? acc_selector.getValue().toString() : null;
        if (selectedAccount == null) {
            error_lbl.setText("Please select an account type");
            return;
        }

        // Get email and password
        String email = email_address_fld.getText();
        String password = password_fld.getText();
        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            error_lbl.setText("Error: fill all fields");
            return;
        }

        // Authenticate with the database
        String role = AuthService.login(email, password);
        if (role == null) {
            error_lbl.setText("Invalid credentials");
            return;
        }

        // Check if selected account matches DB role
        if (!role.equalsIgnoreCase(selectedAccount)) {
            error_lbl.setText("Selected account type does not match your role");
            return;
        }

        // Close login window
        Stage stage = (Stage) error_lbl.getScene().getWindow();
        Model.getInstance().getViewFactory().closeStage(stage);

        // Open the correct dashboard
        switch (role.toUpperCase()) {
            case "CLIENT" -> Model.getInstance().getViewFactory().showCompanyDashboard();
            case "STUDENT" -> Model.getInstance().getViewFactory().showStudentWindow();
            case "ADMIN" -> Model.getInstance().getViewFactory().showAdminWindow();
            case "SUPERVISOR" -> Model.getInstance().getViewFactory().showSupervisorWindow();
            default -> error_lbl.setText("Unknown role");
        }
    }
    @FXML
    private void handle_signup(){
        // Close login window
        Stage stage = (Stage) error_lbl.getScene().getWindow();
        Model.getInstance().getViewFactory().closeStage(stage);

        //open the student signup page
        Model.getInstance().getViewFactory().showStudentSignupWindow();
    }


}
