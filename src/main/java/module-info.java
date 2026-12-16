module com.example.agenciarobin {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.agenciarobin to javafx.fxml;
    opens com.example.agenciarobin.controller to javafx.fxml;
    exports com.example.agenciarobin;
}