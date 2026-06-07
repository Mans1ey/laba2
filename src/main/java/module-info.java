module com.example.lb2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.lb2 to javafx.fxml;
    opens com.example.lb2.controller to javafx.fxml;
    opens com.example.lb2.model to javafx.base;
    opens com.example.lb2.viewmodel to javafx.base;

    exports com.example.lb2;
}