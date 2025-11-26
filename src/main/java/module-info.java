module com.example.crudfacil {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.crudfacil to javafx.fxml;
    exports com.example.crudfacil;
}
