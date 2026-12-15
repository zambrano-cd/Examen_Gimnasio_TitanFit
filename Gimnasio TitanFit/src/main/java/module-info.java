module com.example.gimnasioclv {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.gimnasiotitanfit to javafx.fxml;
    exports com.example.gimnasiotitanfit;
}