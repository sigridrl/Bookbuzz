module bookbuzz.springboot {

    requires transitive bookbuzz.core;
    requires transitive bookbuzz.ui;
    requires spring.boot;
    requires spring.web;
    requires spring.context;
    requires spring.boot.autoconfigure;
    requires spring.beans;
    requires bookbuzz.persistence;
    requires org.mockito;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;

    exports bookbuzz.springboot;

}
