module org.example.freelance {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    //requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires javafx.graphics;
    requires java.desktop;


    opens org.example.freelance.Controllers to javafx.fxml;
    opens org.example.freelance.Controllers.Student to javafx.fxml;
    opens org.example.freelance.Controllers.Admin to javafx.fxml;
    opens org.example.freelance.Controllers.Company to javafx.fxml;
    opens org.example.freelance.Controllers.Supervisor to javafx.fxml;


    exports org.example.freelance;
    exports org.example.freelance.Controllers;
    exports org.example.freelance.Controllers.Company;
    exports org.example.freelance.Controllers.Student;
    exports org.example.freelance.Controllers.Supervisor;
    exports org.example.freelance.Models;
    exports org.example.freelance.Views;
}