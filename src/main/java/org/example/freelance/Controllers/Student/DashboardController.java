package org.example.freelance.Controllers.Student;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.text.Text;
import org.example.freelance.Models.Model;
import org.example.freelance.Service.StudentService;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    public Text active_gig_lbl;
    public Text watching_gig_label;
    public Text completed_gig_lbl;
    public Text amt_earned_lbl;
    public ListView active_gig_listview;
    public ListView watched_gig_listview;
    public Label ratings_lbl;
    public Label completion_rate_lbl;
    public FlowPane skills_flowpane;
    public Label monthly_gig_lbl;
    public Label earned_monthly_lbl;
    public Label month_avg_rating_lbl;
    public Button browse_gig_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
//        int studentId = Model.getInstance().getLoggedInUser().getUserId();

        int activeGigs = StudentService.ActiveGigsService();
        int watchedGigs = StudentService.WatchedGigsService();
//        int completedGigs = StudentService.CompletedGigsService(studentId);

        active_gig_lbl.setText(String.valueOf(activeGigs));
        watching_gig_label.setText(String.valueOf(watchedGigs));
//        completed_gig_lbl.setText(String.valueOf(completedGigs));

        browse_gig_btn.setOnAction(event -> onGig());
    }
    @FXML
    private void onGig(){
        Model.getInstance().getViewFactory().getStudentSelectedMenuItem().set("Gig");
    }

}
