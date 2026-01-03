module org.example.midtermretake {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.midtermretake to javafx.fxml;
    exports org.example.midtermretake;
}