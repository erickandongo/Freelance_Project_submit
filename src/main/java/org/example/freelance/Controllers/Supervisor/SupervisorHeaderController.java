package org.example.freelance.Controllers.Supervisor;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.freelance.Models.Model;

import java.net.URL;
import java.util.ResourceBundle;

public class SupervisorHeaderController implements Initializable {
    public Button notifications_btn;

    @FXML
    private Button logout_btn;

    public void initialize(URL url, ResourceBundle resourceBundle){
        logout_btn.setOnAction(actionEvent -> handleLogout());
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
