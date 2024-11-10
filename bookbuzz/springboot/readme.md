# Springboot module
This module establishes a REST API designed to be accessible by multiple frontends through standard REST API calls. Built using the Spring Boot framework, this REST API enables the frontend to interact with it for data retrieval and management. To access data via the API, connect to http://localhost:8080/api and perform various REST HTTP requests.

_**Implemented HTTP-requests:**_
* **GET _/bookbuzz_** - Retrieves the full Bookbuzz collection.

* **GET _/bookbuzz/wishlist_** - Retrieves the books currently on the wishlist.

* **GET _/bookbuzz/reviewed-books_** - Retrieves the books that have been reviewed.

* **GET _/bookbuzz/title/{title}_** - Searches and returns books with a specified title.

* **GET _/bookbuzz/author/{author}_** - Searches and returns books by a specified author.

* **POST _/bookbuzz/wishlist_** - Adds a book to the wishlist.

* **POST _/bookbuzz/reviewed-books_** - Adds a book to the reviewed list.

* **PUT _/bookbuzz_** - Saves the current Bookbuzz collection.

---
### _**Packages**_:
* [bookbuzz.springboot](src/main/java/bookbuzz/springboot/) - The main application class that starts the Springboot server.

### _**Classes**_:
* [BookbuzzApplication](src/main/java/bookbuzz/springboot/BookbuzzApplication.java) - The main application class that starts the Springboot server.

* [BookbuzzService](src/main/java/bookbuzz/springboot/BookbuzzService.java) - Provides the business logic for managing Bookbuzz data, including handling local or remote access to book data based on availability.

* [BookbuzzSpringController](src/main/java/bookbuzz/springboot/BookbuzzSpringController.java) - The REST API controller that defines the endpoints and maps them to methods in the [BookbuzzService](src/main/java/bookbuzz/springboot/BookbuzzService.java) class.


### _**Tests**_:
OPPDATER

* [BookbuzzApplicationTest]

---
## Testing the REST API
OPPDATER

Mockito and JUnit are used to test the API endpoints in the Springboot module. The tests simulate HTTP requests and validate the responses to ensure the API functions as expected. Mocking allows testing without starting the server.

---
### _**Class diagram**_:


---
## Important Dependencies
* __Core__
* __Persistence__
* __Jackson__

---
This module has its own pom.xml file, which is responsible for building the module with its respected dependencies and plugins, such as Springboot, JaCoCo, Checkstyle, Spotbugs and Jackson.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md)