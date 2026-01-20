package org.example.freelance.Controllers.Student;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.freelance.Models.Model;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentHeaderController implements Initializable {

    @FXML
    private Button notification_btn;

    @FXML
    private Button logout_btn;

    @FXML
    private Button dashboard_btn;

    @FXML
    private Button gigs_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        logout_btn.setOnAction(actionEvent -> handleLogout());
        addListeners();
    }

    private void addListeners(){
        dashboard_btn.setOnAction(event -> onDashboard());
        gigs_btn.setOnAction(event -> onGig());
    }

    private void onDashboard(){
        Model.getInstance().getViewFactory().getStudentSelectedMenuItem().set("Dashboard");
    }

    private void onGig(){
        Model.getInstance().getViewFactory().getStudentSelectedMenuItem().set("Gig");
    }

    @FXML
    private void handleLogout() {

        // 1. Get current stage (dashboard window)
        Stage stage = (Stage) logout_btn.getScene().getWindow();

        // 2. Close dashboard
        Model.getInstance().getViewFactory().closeStage(stage);

        // 3. Open login window
        Model.getInstance().getViewFactory().showLoginWindow();
    }

}
