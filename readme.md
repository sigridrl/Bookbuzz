# BookBuzz-project

This is a personal bookreview-app for organization and storage of books. [For more information checkout README](./bookbuzz/readme.md)

[open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2432/gr2432?new)

## Information about project

Maven is used for building and running the project.

### Building the project

To build, run the following command from the `/bookbuzz` directory. This will run all tests and quality checks.

```bash
mvn clean install
```

### Running the project

#### Locally

To start the app locally, run the following command from the `/bookbuzz/ui` directory.

```bash
mvn javafx:run
```

#### Remotely

To start the app remotely, run first the following command from the `/bookbuzz/springboot` directory

```bash
mvn spring-boot:run
```

[See the OpenAPI documentation](http://localhost:8080/swagger-ui/index.html)

Then, in a new terminal, run the following command from the `/bookbuzz/ui` directory

```bash
mvn javafx:run -Premote
```

### Test coverage report

To see the test coverage report open the `/bookbuzz/{module}/target/site/jacoco/index.html` file, where {module} is the module you want the coverage report for.

### Shippable

To download the app in you computer, run the following commands from the `/bookbuzz/ui` directory

```bash
mvn javafx:jlink
mvn jpackage:jpackage
```

Then run the `/bookbuzz/ui/target/dist/BookBuzzApp-1.0.0.exe` file for windows. For IOS, the file is a different file-type.


## Use of Artificial Intelligence

The use of AI in this project is restricted to simple assistment in regards to managing error codes and potentialt Git issues that we are not able to understand on our own. More detailed description of the use for each release can be found under docs and the wanted release.

## Requirements

* **Java 17**: This project is built using Java 17.
[Download Java 17](https://www.oracle.com/java/technologies/javase-jdk17-downloads.html)
* **Maven 4.0.0** The project is managed with Maven
[Download Maven 4.0.0](https://maven.apache.org/download.cgi)

## Dependencies

* **JUnit 5.10.0**: Used to test the code in the project.
* **JavaFX 17.0.1**: Used for the UI of the app.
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
          * bookbuzz
            * core
              * The main codebase for the project is located here, example: Book, bookManager etc.
      * test
        * java
          * bookbuzz
            * core
              * The tests for the core package are located here
  * ui
    * src
      * main
        * java
          * bookbuzz
            * ui
              * The code for user interface is located here. The BookbuzzApp.java is the entry for the application, and is located here
              * The controller is also located here
        * resources
          * bookbuzz
            * ui
              * The fxml-files are located here, which define the user interface.
      * test
        * java
          * bookbuzz
            * ui
              * The test for the bookbuzzApp is located here
  * persistence
    * src
      * main
        * java
          * bookbuzz
            * persistence
              * Here are the necessary classes for handling files, both filereading and writing. The files are saved in JSON so the serializers and deserializers are located here.
        * resources
          * bookbuzz
            * persistence
              * Contains the configuration for logging in JSON
      * test
        * java
          * bookbuzz
            * persistence
              * The tests for persistence are all located heres
