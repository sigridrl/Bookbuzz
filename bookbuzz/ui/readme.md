# UI Module
The UI module in Bookbuzz is responsible for the application's frontend, developed using JavaFX and FXML. It includes FXML file and controller to manage scene transitions and user interactions. The UI module displays lists of reviewed and wishlisted books and allows users to add, search, and manage book entries. This module relies on the core, persistence  and springboot modules to access and manipulate data for books, reviews, and ratings.

---
### _**Packages**_:
* [bookbuzz.ui](src/main/java/bookbuzz/ui/) - Contains the main application and controller classes for the Bookbuzz UI.

### _**Classes**_:
* [BookbuzzApp](src/main/java/bookbuzz/ui/BookbuzzApp.java)

* [BookbuzzController](src/main/java/bookbuzz/ui/BookbuzzController.java)

* [BookbuzzAccess](src/main/java/bookbuzz/ui/BookbuzzAccess.java)

* [LocalAccess](src/main/java/bookbuzz/ui/LocalAccess.java)

* [RemoteAccess](src/main/java/bookbuzz/ui/RemoteAccess.java)

### _**Tests**_:
* [BookbuzzAppTest](src/test/java/bookbuzz/ui/BookbuzzAppTest.java)

* [BookbuzzController](src/test/java/bookbuzz/ui/BookbuzzControllerTest.java)

---
## Testing the UI Module
The UI module’s tests focus on verifying that the primary components load correctly and that user actions trigger the expected controller methods. The `BookbuzzAppTest` ensures the main application initializes without errors. `BookbuzzControllerTest` covers interactions with the UI components, confirming that adding and searching books function as intended.

---
### _**Class diagram**_:

---
## Important Dependencies
* __Core__ - Provides `Book`, `BookList` and `BookBuzz` data structures required by the UI.
* __Core__ - Accesses core classes like `Book`, `BookList`, and `BookBuzz` for data management.
* __Persistence__ - Manages local data storage and retrieval for book information.
* __JavaFX__ - For creating the graphical user interface, handling UI components, and managing layout files.

---

This module has its own pom.xml file to manage dependencies and plugins necessary for building and testing the UI module. Key dependencies include:
* __JUnit__ - For running unit tests.
* __Mockito__ - For mocking and verifying behavior in tests.
* __JaCoCo__ - For test coverage reporting.
* __Spotbugs__ - For identifying potential bugs in the code.
* __Checkstyle__ - For maintaining code consistency.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md)