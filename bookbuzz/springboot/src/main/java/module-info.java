module bookbuzz.springboot {

    requires transitive bookbuzz.core;
    requires transitive bookbuzz.ui;
    requires spring.boot;
    requires spring.web;
    requires spring.core;
    requires spring.context;
    requires spring.boot.autoconfigure;
    requires spring.beans;
    requires bookbuzz.persistence;
    requires org.mockito;
    requires com.fasterxml.jackson.core;
    requires transitive com.fasterxml.jackson.databind;


    opens bookbuzz.springboot to spring.web, spring.beans, spring.context, spring.core, org.mockito, spring.boot.test;

}
