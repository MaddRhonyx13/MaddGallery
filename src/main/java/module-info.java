module com.example.tumisang {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.madd to javafx.fxml;
    exports com.example.madd;
}