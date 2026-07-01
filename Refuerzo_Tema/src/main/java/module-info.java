module org.example.refuerzo_tema {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.refuerzo_tema to javafx.fxml;
    exports org.example.refuerzo_tema;
}