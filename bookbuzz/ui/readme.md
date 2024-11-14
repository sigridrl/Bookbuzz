# UI Module
The UI module in Bookbuzz is responsible for the application's frontend, developed using JavaFX and FXML. It contains the FXML file and controllers to manage scene transitions and user interactions. This module displays lists of reviewed and wishlisted books, and allows users to add, search, and manage book entries. The UI module relies on the Core, Persistence, and Springboot modules to access and manipulate data for books, reviews, and ratings.

---
### _**Packages**_:
* [bookbuzz.ui](src/main/java/bookbuzz/ui/) - Contains the main application, access implementations, and controller classes for the `Bookbuzz` UI.

### _**Classes**_:
* [BookbuzzApp](src/main/java/bookbuzz/ui/BookbuzzApp.java) - Main application class responsible for initializing and launching the UI.

* [BookbuzzRemoteApp](src/main/java/bookbuzz/ui/BookbuzzRemoteApp.java) - Alternative main application class for remote setup using REST API.

#### _Controller class:_
* [BookbuzzController](src/main/java/bookbuzz/ui/BookbuzzController.java) - Manages user interactions and updates the model. Responsible for handling actions related to adding, reviewing, and searching books.

#### _Access classes:_
* [BookbuzzAccess](src/main/java/bookbuzz/ui/BookbuzzAccess.java) - Interface defining methods to interact with the `Bookbuzz` application’s book data.

* [LocalAccess](src/main/java/bookbuzz/ui/LocalAccess.java) - Implements `BookbuzzAccess` for local data access, using a JSON file for storage.

* [RemoteAccess](src/main/java/bookbuzz/ui/RemoteAccess.java) - Implements `BookbuzzAccess` for remote data access, connecting to a REST API.

### _**Resources**_:
* [Bookbuzz.fxml](src/main/resources/bookbuzz/ui/Bookbuzz.fxml) - FXML file defining the main UI layout for the application.

### _**Tests**_:
* [BookbuzzAppTest](src/test/java/bookbuzz/ui/BookbuzzAppTest.java) - Tests the app.

* [BookbuzzControllerTest](src/test/java/bookbuzz/ui/BookbuzzControllerTest.java) - Tests the `BookbuzzController` class.

* [BookbuzzRemoteAppTest](src/test/java/bookbuzz/ui/BookbuzzRemoteAppTest.java) - Tests the alternative app that interacts with remote data through the REST API. 

* [LocalAccessTest](src/test/java/bookbuzz/ui/LocalAccessTest.java) - Tests the `LocalAccess` class.

* [RemoteAccessTest](src/test/java/bookbuzz/ui/RemoteAccessTest.java) - Tests the `RemoteAccess` class using WireMock.


---
## Testing the UI Module
The UI module’s tests focus on verifying that primary components load correctly and that user actions trigger the expected controller methods.

* **Application Tests** ensure that the main application initializes without errors and that key UI components are responsive.

* **Controller Tests** cover user interactions, confirming that adding books to wishlists, reviewing books, and search functionality work as expected.

* **Access Tests** validate both local and remote data storage, retrieval, and filtering. WireMock is used in remote access tests to simulate server responses and verify correct handling of HTTP requests.

---
### _**Class diagram**_:

![Class Diagram for UI Module](/docs/release3/diagrams/resources/classDiagramUI.png)
---
## Important Dependencies
* __Core__  Provides `Book`, `BookList`, and `BookBuzz` data structures required by the UI.
* __Persistence__ - Manages local data storage and retrieval for book information.
* __WireMock__ For simulating HTTP requests and responses in remote access tests.
* __JavaFX__ - For creating the graphical user interface, handling UI components, and managing layout files.

---

This module has its own pom.xml file to manage dependencies and plugins necessary for building and testing the UI module. Key dependencies include:
* __JUnit__ - For running unit tests.
* __Mockito__ - For mocking and verifying behavior in tests.
* __JaCoCo__ - For test coverage reporting.
* __Spotbugs__ - For identifying potential bugs in the code.
* __Checkstyle__ - For maintaining code consistency.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md#ui)