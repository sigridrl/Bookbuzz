module bookbuzz.springboot {

    requires transitive bookbuzz.core;
    requires transitive bookbuzz.ui;
    requires spring.boot;
    requires spring.web;
    requires spring.context;
    requires spring.boot.autoconfigure;
    requires spring.beans;
    
    exports bookbuzz.springboot;

}
