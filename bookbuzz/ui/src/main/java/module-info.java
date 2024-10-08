module bookbuzz.ui {
    exports bookbuzz.ui;

    requires javafx.fxml;
    requires transitive javafx.controls;
    requires transitive javafx.graphics;
    requires bookbuzz.core;
    requires transitive bookbuzz.persistence;

    opens bookbuzz.ui to javafx.graphics, javafx.fxml, org.testfx, org.mockito; // noe de hadde skrevet i sin
    // module-info for ui, vet
    // ikke hva
    // den gjør

}
