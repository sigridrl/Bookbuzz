# Springboot module
This module establishes a REST API designed to be accessible by multiple frontends through standard REST API calls.  It is built with the Spring Boot framework to facilitate easy configuration and deployment. To access data via the API, connect to http://localhost:8080/api and perform various REST HTTP requests.

_**Implemented HTTP-requests:**_
* **GET _/bookbuzz_** - Retrieves the full Bookbuzz collection.

* **GET _/bookbuzz/wishlist_** - Retrieves the books currently in the wishlist.

* **GET _/bookbuzz/reviewed-books_** - Retrieves the books that have been reviewed.

* **GET _/bookbuzz/title/{title}_** - Searches and returns books with a specified title.

* **GET _/bookbuzz/author/{author}_** - Searches and returns books by a specified author.

* **POST _/bookbuzz/wishlist_** - Adds a book to the wishlist.

* **POST _/bookbuzz/reviewed-books_** - Adds a book to the reviewed list.

* **PUT _/bookbuzz_** - Saves the current Bookbuzz collection.

---
### _**Packages**_:
* [bookbuzz.springboot](src/main/java/bookbuzz/springboot/) - Contains the main application and service classes for the Spring Boot module.

### _**Classes**_:
* [BookbuzzApplication](src/main/java/bookbuzz/springboot/BookbuzzApplication.java) - The main application class that starts the Springboot server.

* [BookbuzzService](src/main/java/bookbuzz/springboot/BookbuzzService.java) - Provides the business logic for managing Bookbuzz data, including handling local or remote access to book data based on availability.

* [BookbuzzSpringController](src/main/java/bookbuzz/springboot/BookbuzzSpringController.java) - The REST API controller that defines the endpoints and maps them to methods in the [BookbuzzService](src/main/java/bookbuzz/springboot/BookbuzzService.java) class.


### _**Tests**_:
* [BookbuzzApplicationTest](src/test/java/bookbuzz/springboot/BookbuzzApplicationTest.java) - Tests the REST API using HTTP request with MockMvc.

* [BookbuzzServiceTest](src/test/java/bookbuzz/springboot/BookbuzzServiceTest.java) - Tests the `BookbuzzService` class.

---
## Testing the REST API
We use Mockito to test the REST API by mocking HTTP requests with MockMvc. MockMvc lets us simulate calls to the API endpoints without starting the server, so we can test everything locally. The @AutoConfigureMockMvc annotation sets up MockMvc with the Spring Boot context, allowing us to test the API at localhost:8080/api.

With Mockito, we mock the dependencies in bookbuzz.springboot and use Jackson to handle JSON parsing for Bookbuzz objects. This setup ensures we can verify the API’s behavior efficiently without running the full server.

---
### _**Class diagram**_:

![Class Diagram for Springboot Module](/docs/release3/diagrams/resources/classDiagramSpringBoot.png)

---
## Important Dependencies
* __Core__  - Provides core data models such as `Book`, `BookList`, and `BookBuzz`.
* __ui__ - Manages access and interactions with core data in the application.
* __Jackson__ - Handles JSON serialization and deserialization in the REST API.

---
The module has a pom.xml file that manages dependencies and plugins necessary for building and maintaining this module. Key dependencies include:
* __Spring Boot__ - Provides the framework for building and running the REST API.
* __JUnit__ - For running unit and integration tests.
* __Mockito__ - For mocking objects and testing REST API endpoints.
* __MockMvc__ - Simulates HTTP requests for testing API endpoints without starting a server.
* __JaCoCo__ - For generating test coverage reports.
* __Spotbugs__ - For static analysis to identify potential bugs in the code.
* __Checkstyle__ - Ensures consistent code style and formatting.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md#springboot)

[< Return to _Release 3_](/docs/release3/docsRelease3.md)