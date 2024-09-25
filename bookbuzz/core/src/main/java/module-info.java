module bookbuzz.core {
	requires transitive com.fasterxml.jackson.databind;
    requires transitive com.fasterxml.jackson.core;

    exports core;
    exports json;
}
