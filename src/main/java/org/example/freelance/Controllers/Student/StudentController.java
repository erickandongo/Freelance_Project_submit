package org.example.freelance.Controllers.Student;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;
import org.example.freelance.Models.Model;



import java.net.URL;
import java.util.ResourceBundle;

public class StudentController implements Initializable {

    @FXML
    private BorderPane student_parent;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        Model.getInstance().getViewFactory().getStudentSelectedMenuItem().addListener((observableValue, oldVal, newVal)->{
            switch (newVal){
                case "Gig" -> student_parent.setCenter(Model.getInstance().getViewFactory().getGigsView());
                default -> student_parent.setCenter(Model.getInstance().getViewFactory().getDashboardView());
            }
        });
    }
}
