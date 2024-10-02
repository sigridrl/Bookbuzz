module bookbuzz.persistence {
    requires transitive com.fasterxml.jackson.databind;
    requires transitive com.fasterxml.jackson.core;
    requires transitive bookbuzz.core;

    exports bookbuzz.persistence;
}
