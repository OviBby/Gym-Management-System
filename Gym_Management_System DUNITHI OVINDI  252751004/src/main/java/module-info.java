module lk.ijse.gym_management_system {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens lk.ijse.gym_management_system to javafx.fxml;
    exports lk.ijse.gym_management_system;
}