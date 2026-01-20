package org.example.freelance.Views;

import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import org.example.freelance.Controllers.Admin.AdminController;
import org.example.freelance.Controllers.Company.CompanyController;
import org.example.freelance.Controllers.Student.StudentController;
import org.example.freelance.Controllers.Supervisor.SupervisorController;


public class ViewFactory {

    //Admin View
    private ScrollPane adminDashboardView;

    // student View
    private final StringProperty studentSelectedMenuItem;
    private ScrollPane dashboardView;
    private AnchorPane gigsView;

    public ViewFactory(){
        this.studentSelectedMenuItem = new SimpleStringProperty("");
    }

    public StringProperty getStudentSelectedMenuItem(){
        return studentSelectedMenuItem;
    }

    public ScrollPane getDashboardView(){
        if(dashboardView == null){
            try{
                dashboardView = new FXMLLoader(getClass().getResource("/FXML/Student/Dashboard.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return  dashboardView;
    }

    public ScrollPane getAdminDashboardView(){
        if(adminDashboardView == null){
            try {
                adminDashboardView = new FXMLLoader(getClass().getResource("/FXML/Admin/AdminDashboard.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return adminDashboardView;
    }

    public AnchorPane getGigsView(){
        if(gigsView == null){
            try {
                gigsView = new FXMLLoader(getClass().getResource("/FXML/Student/Gigs.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return gigsView;
    }
    public void showLandingWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/landing.fxml"));
        createStage(loader);
    }
    public void showLoginWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Login.fxml"));
        createStage(loader);
    }

    public void showStudentSignupWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Student_Signup.fxml"));
        createStage(loader);
    }

    public void showStudentWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Student/Student.fxml"));
        StudentController StudentController = new StudentController();
        loader.setController(StudentController);
        createStage(loader);
    }
    public void showCompanyDashboard(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Company/Company.fxml"));
        CompanyController CompanyController = new CompanyController();

        createStage(loader);
    }

    public void showAdminWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Admin/Admin.fxml"));
        AdminController AdminController = new AdminController();
        loader.setController(AdminController);
        createStage(loader);
    }

    public void showSupervisorWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Supervisor/Supervisor.fxml"));
        SupervisorController SupervisorController = new SupervisorController();
        loader.setController(SupervisorController);
        createStage(loader);
    }

    public void createStage(FXMLLoader loader){
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        }catch (Exception e){
            e.printStackTrace();
        }

        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Freelance");
        stage.show();
    }

    public void closeStage(Stage stage){
        stage.close();
    }

}
