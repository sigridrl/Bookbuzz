module bookbuzz.ui {
    exports bookbuzz.ui;

    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires bookbuzz.core;
    requires bookbuzz.persistence;

    opens bookbuzz.ui to javafx.graphics, javafx.fxml; // noe de hadde skrevet i sin module-info for ui, vet ikke hva den gjør
}
