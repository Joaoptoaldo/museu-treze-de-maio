module com.example.feedmuseutrezemaio {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.feedmuseutrezemaio to javafx.fxml;
    exports com.example.feedmuseutrezemaio;
}