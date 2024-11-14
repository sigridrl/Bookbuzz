# GR2432 - IT901 - BookBuzz
This is group 32's IT1901 project. This is a personal bookreview-app for organization and storage of books. For more information about the BookBuzz project check out [this readme](./bookbuzz/readme.md)

[open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2432/gr2432?new)

## Information about project

Maven is used for building and running the project.

To build, run the following command from the `/bookbuzz` directory. This will run all tests and quality checks.

```bash
mvn clean install
```

To start the app, run the following command from the `/bookbuzz/ui` directory.

```bash
mvn javafx: run
```

To see the test coverage report, run the following command from the `/bookbuzz/` directory, and open the `/bookbuzz/{module}/target/site/jacoco/index.html` file.

```bash
mvn clean install
```

{module} is the module you want the coverage report for.

To run the spring boot server, run the following commands in the root directory:

```bash
mvn clean compile
cd springboot
mvn spring-boot:run
```

[See the OpenAPI documentation](http://localhost:8080/swagger-ui/index.html)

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

