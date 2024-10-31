module bookbuzz.ui {

    requires javafx.fxml;
    requires transitive javafx.controls;
    requires transitive javafx.graphics;
    requires transitive bookbuzz.core;
    requires transitive bookbuzz.persistence;
    requires org.mockito;

    
    exports bookbuzz.ui;
    opens bookbuzz.ui to javafx.graphics, javafx.fxml, org.testfx, org.mockito;

}
