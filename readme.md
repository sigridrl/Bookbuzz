# BookBuzz-project
This is a personal bookreview-app for organization and storage of books. [For more information checkout README](./bookbuzz/readme.md)
 
[open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2432/gr2432?new)

## Information about project
Maven is used for building and running the project.

To build, run `mvn clean install` from the root project (bookbuzz directory), which will run all tests and quality checks.

To start the app, run `mvn javafx: run` in /bookbuzz/ui. 

We used JaCoCo for checking how much of our code our tests cover.
To find the JaCoCo report, run `mvn clean install` and then open {module}/target/site/jacoco/index.html.


## Use of Artificial Intelligence
The use of AI in this project is restricted to simple assistment in regards to managing error codes and potentialt Git issues that we are not able to understand on our own. More detailed description of the use for each release can be found under docs and the wanted release.

## Requirements
* **Java 17**: This project is built using Java 17.
* **Maven 4.0.0** The project is managed with Maven

## Dependencies
* **JUnit 5.10.0**: Used to test the code in the project.
* **JavaFX 21.0.1**: Used for the UI of the app.
* **TestFX 4.0.16**: Used to test the UI of the app.
* **JaCoCo 0.8.8**: Used for generating code coverage reports.
* **Mockito 5.14.1**: Used for mocking objects in tests.
* **SpotBugs 4.8.6.0**: Used to check for possible bugs in the code.
* **Checkstyle 10.18.0**: Used to check the code for style errors.
* **Jackson 2.17.0**: Used to parse and serialize JSON data.

## Directory Structure
The project´s directory structure is organized as follows:

* bookbuzz
  * core
    * src
      * main
        * java
          * core
            * The main codebase for the project is located here, example: Book, bookManager etc.
      * test
        * java
          * core
            * The tests for the core package are located here
  * ui
    * src
      * main
        * java
          * ui
            * The code for user interface is located here. The BookbuzzApp.java is the entry for the application, and is located here
            * The controller is also located here
        * resources
            * ui
              * The fxml-files are located here, which define the user interface.
      * test
        * java
          * ui
            * The test for the bookbuzzApp is located here
  * persistence
    * src
      * main
        * java
          * persistence
            * Here are the necessary classes for handling files, both filereading and writing. The files are saved in JSON so the serializers and deserializers are located here.
        * resources
          * persistence
            * Contains the configuration for logging in JSON
      * test
        * java
          * persistence
            * The tests for persistence are all located heres


