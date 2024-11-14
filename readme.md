# GR2432 - IT1901 - BookBuzz
This is group 32's IT1901 project. This is a personal bookreview-app for organization and storage of books. For more information about the BookBuzz project check out [this readme](./bookbuzz/readme.md)

[open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2432/gr2432?new)

## Information about project

Maven is used for building and running the project.

### Building the project

To build, run the following command from the `/bookbuzz` directory. This will run all tests and quality checks.

```bash
mvn clean install
```

The following steps assume you have built the project beforehand.

### Running the project

#### Locally

To start the app locally, run the following command from the `/bookbuzz/ui` directory.

```bash
mvn javafx: run -Plocal
```

#### Remotely

To start the app remotely, run the following command from the `/bookbuzz/springboot` directory.

```bash
mvn spring-boot:run
```

Then, in a new terminal, run the following command from the `/bookbuzz/ui` directory,

```bash
mvn javafx:run
```

[See the OpenAPI documentation](http://localhost:8080/swagger-ui/index.html)

### Shippable 

To download the app to your computer, run the following commands from the `/bookbuzz/ui` directory. 

```bash
mvn javafx:jlink
mvn jpackage:jpackage
```

#### IOS

Then run the `/bookbuzz/ui/target/dist/BookBuzzApp-1.0.0.dmg` file.

#### Windows 

To be able to make the installer file, you have to [download WiX](https://github.com/wixtoolset/wix3/releases) version 3.14. 

Scroll down to _assets_ and click the **wix314.exe**-file and install.

Then run the `/bookbuzz/ui/target/dist/BookBuzzApp-1.0.0.exe` file.


### Test coverage

To see the test coverage report, build the project, and open the `/bookbuzz/{module}/target/site/jacoco/index.html` file.

{module} is the module you want the coverage report for.


## Use of Artificial Intelligence

The use of AI in this project is restricted to simple assistment in regards to managing error codes and potentialt Git issues that we are not able to understand on our own. More detailed description of the use for each release can be found under docs and the wanted [release](#release-documentation).

## Requirements

* **Java 17**: This project is built using Java 17.
[Download Java 17](https://www.oracle.com/java/technologies/javase-jdk17-downloads.html)
* **Maven 4.0.0** The project is managed with Maven
[Download Maven 4.0.0](https://maven.apache.org/download.cgi)

## Dependencies

* **JavaFX 21.0.2**: Used for the UI of the app.
* **Jackson 2.17.0**: Used to parse and serialize JSON data.
* **Spring Boot 3.3.0**: Used to set up REST API.
* **JUnit 5.10.0**: Used to test the code in the project.
* **Mockito 5.14.1**: Used for mocking objects in tests.
* **Wire Mock 3.0.1**: Used for testing Springboot.
* **TestFX 4.0.18**: Used to test the UI of the app.
* **JaCoCo 0.8.8**: Used for generating code coverage reports.
* **SpotBugs 4.8.6.0**: Used to check for possible bugs in the code.
* **Checkstyle 10.18.0**: Used to check the code for style errors.


## Release documentation

* [Release 1](docs/release1/docsRelease1.md)
* [Release 2](docs/release2/docsRelease2.md)
* [Release 3](docs/release3/docsRelease3.md)

## Contributors

Maia Austigard

Tess Eirin Landmark

Sigrid Rabben Ludvigsen

Karya Elisabeth Vindstad