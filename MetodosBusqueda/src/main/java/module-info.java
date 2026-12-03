module com.leydisystems.metodosbusqueda {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.leydisystems.metodosbusqueda.classes to javafx.fxml;
    opens com.leydisystems.metodosbusqueda.controller to javafx.fxml;
    exports com.leydisystems.metodosbusqueda;
}