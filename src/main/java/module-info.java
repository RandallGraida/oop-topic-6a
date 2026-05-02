module com.example.studentsubsidyapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.studentsubsidyapp to javafx.fxml;
    exports com.example.studentsubsidyapp;
}
