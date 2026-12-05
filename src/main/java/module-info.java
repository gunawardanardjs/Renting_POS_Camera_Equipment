module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires java.sql;

    opens lk.ijse to javafx.fxml;
    exports lk.ijse;
    exports lk.ijse.controller;
    opens lk.ijse.controller to javafx.fxml;
    exports lk.ijse.dto;
    opens lk.ijse.dto to javafx.fxml;
    exports lk.ijse.dto.tm;
    opens lk.ijse.dto.tm to javafx.fxml;
}
