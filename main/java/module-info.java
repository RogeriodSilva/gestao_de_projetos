module una.project1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens una.project1 to javafx.fxml;
    exports una.project1;
}