package org.example.freelance.Controllers;

import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.freelance.Models.Model;
import org.example.freelance.Service.StudentService;
import javafx.fxml.FXML;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentSignupController implements Initializable {


    public TextField full_name_fld;
    public TextField password_fld;
    public ChoiceBox acc_selector;
    public TextField email_address_fld1;
    public TextField confirm_password_fld;
    public Label error_lbl;
    public Button create_account_btn;
    public Hyperlink login_link;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        create_account_btn.setOnAction(actionEvent -> handleSignup());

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
    private void handleSignup() {
        String fullName = full_name_fld.getText();
        String email = email_address_fld1.getText();
        String password = password_fld.getText();
        String confirm_password = confirm_password_fld.getText();

        if (email.isEmpty() || password.isEmpty()) {
            error_lbl.setText("Fill all fields!");
            return;
        }

        boolean success = StudentService.signup(fullName, email, password);

        if (success) {
            error_lbl.setText("Signup successful!");
            // close signup stage
            Stage stage = (Stage) error_lbl.getScene().getWindow();
            stage.close();

            // open student dashboard
            Model.getInstance().getViewFactory().showStudentWindow();
        } else {
            error_lbl.setText("Email already exists or error occurred.");
        }
    }
    @FXML
    private void goto_login(){
        // Close login window
        Stage stage = (Stage) error_lbl.getScene().getWindow();
        Model.getInstance().getViewFactory().closeStage(stage);

        //open the student signup page
        Model.getInstance().getViewFactory().showLoginWindow();
    }

}
