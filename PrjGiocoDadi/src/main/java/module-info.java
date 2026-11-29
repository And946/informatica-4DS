module com.example.prjgiocodadi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prjgiocodadi to javafx.fxml;
    exports com.example.prjgiocodadi;
}