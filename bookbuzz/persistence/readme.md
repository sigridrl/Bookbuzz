# Persistence module

The Persistence module is responsible for reading and writing Bookbuzz data to JSON files. It utilizes the Jackson library to serialize and deserialize Bookbuzz objects such as Book, BookList, ReviewedBooks, and WishList. This module interacts with the Core module to manage and persist data. The persistence module also contains the stored bookbuzz jsonfiles, located inside the resources folder.

---

### **Storage File**
* [bookbuzz.json](src/main/resources/bookbuzz/persistence/Bookbuzz.json) - The main JSON file storing Bookbuzz data, including reviewed books and wishlists.

---
### **Jackson**
The Persistence module uses Jackson, a Java library, to handle JSON serialization and deserialization. Jackson converts Java objects into JSON format and vice versa, simplifying data storage and retrieval. Through Jackson, the `BookbuzzPersistence` class manages JSON reading and writing operations for core Bookbuzz objects.

---

### _**Packages**_
* [bookbuzz.persistence](src/main/java/bookbuzz/persistence/) - Contains classes for handling JSON serialization and deserialization of `Bookbuzz` objects.

### _**Classes**_
* [BookbuzzPersistence](src/main/java/bookbuzz/persistence/BookbuzzPersistence.java) -  Main class for managing data persistence. Reads and writes `BookBuzz` data to JSON files.

* [BookbuzzModule](src/main/java/bookbuzz/persistence/BookbuzzModule.java) - Main handler for data persistence in the `Bookbuzz` project. It manages reading and writing `BookBuzz` data to JSON files, enabling seamless data storage and retrieval. 

#### _Serializers and Deserializers_
* [BookbuzzSerializer](src/main/java/bookbuzz/persistence/BookbuzzSerializer.java) - Serializes a `BookBuzz` object to JSON format, including `ReviewedBooks` and `WishList`.

* [BookbuzzDeserializer](src/main/java/bookbuzz/persistence/BookbuzzDeserializer.java) - Deserializes a JSON structure into a `BookBuzz` object, restoring `ReviewedBooks` and `WishList`.

* [BookListSerializer](src/main/java/bookbuzz/persistence/BookListSerializer.java) - Serializes `BookList` objects, handling both `ReviewedBooks` and `WishList` subtypes.

* [BookListDeserializer](src/main/java/bookbuzz/persistence/BookListDeserializer.java) - Deserializes JSON data into either `ReviewedBooks` or `WishList` objects based on JSON structure.

* [BookSerializer](src/main/java/bookbuzz/persistence/BookSerializer.java) - Serializes a `Book` object.

* [BookDeserializer](src/main/java/bookbuzz/persistence/BookDeserializer.java) - Deserializes JSON data into a `Book` object.

### _**Tests**_
* [BookbuzzPersistenceTest](src/test/java/bookbuzz/persistence/BookbuzzPersistenceTest.java) - Tests the `BookbuzzPersistence` class.

* [BookbuzzModuleTest](src/test/java/bookbuzz/persistence/BookbuzzModuleTest.java) - Tests the `BookbuzzModule` for registration of serializers and deserializers.

* [BookbuzzSerializerTest](src/test/java/bookbuzz/persistence/BookbuzzSerializerTest.java) - Tests the `BookbuzzSerializer` class.

* [BookbuzzDeserializerTest](src/test/java/bookbuzz/persistence/BookbuzzDeserializerTest.java) - Tests the `BookbuzzDeserializer` class.

* [BookListSerializerTest](src/test/java/bookbuzz/persistence/BookListSerializerTest.java) - Tests the `BookListSerializer` class.

* [BookListDeserializerTest](src/test/java/bookbuzz/persistence/BookListDeserializerTest.java) - Tests the `BookListDeseralizer` class.

* [BookSerializerTest](src/test/java/bookbuzz/persistence/BookSerializerTest.java) - Tests the `BookSerializer` class.

* [BookDeserializerTest](src/test/java/bookbuzz/persistence/BookDeserializerTest.java) - Tests the `BookDeserializer` class.

---
### _**Class Diagram**_:

![Class Diagram for Persistence Module](/docs/release3/diagrams/resources/classDiagramPersistence.png)

---

## Testing the Persistence Module
The Persistence module includes comprehensive tests to validate data integrity and JSON structure during serialization and deserialization. Unit tests ensure that `BookBuzz` data is correctly stored and retrieved in JSON format, retaining its structure and values. Mockito is used to mock certain objects and dependencies, particularly in tests like `BookbuzzSerializerTest`, where mock objects help validate interactions and behavior without needing actual data files. These tests also confirm that exceptions are properly thrown for missing or invalid files, enhancing the robustness and reliability of data persistence in the Bookbuzz application.

---
## Important Dependencies

* __Core__ - Accesses core classes like `Book`, `BookList`, and `BookBuzz` for data management.
* __Jackson__ - For JSON serialization and deserialization, allowing complex object conversion.
Build and Dependencies

---

The module has a pom.xml file that manages dependencies and plugins necessary for building and maintaining this module. Key dependencies include:
* __JUnit__ - For running unit tests.
* __Mockito__ - For mocking and verifying behavior in tests.
* __JaCoCo__ - For test coverage reporting.
* __Spotbugs__ - For identifying potential bugs in the code.
* __Checkstyle__ - For maintaining code consistency.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md#persistence)

