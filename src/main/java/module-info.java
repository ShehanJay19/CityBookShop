module com.citybookshop.citybookshop {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.citybookshop to javafx.fxml;
    exports com.citybookshop;
    exports com.citybookshop.controller;
    opens com.citybookshop.controller to javafx.fxml;
}