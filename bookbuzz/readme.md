# BookBuzz-project

We have taken inspiration from the app Letterboxd, but instead chosen to focus on reviews of books instead of movies.
The purpose of the app is to give you an overview of the books you have read and the ones you want to read. On the app's homepage, the user can scroll through the list of either reviewed books or books in the wishlist.
This allows you to keep track of books you want to recommend to others and find books that others have previously recommended to you!

The main focus is to add your own review of the book you have read; add a book with TITLE, AUTHOR, and COMMENT. You also need to rate the book from 1 to 5 stars.


The app will have a separate function that allows you to add books you want to read in a dedicated list, where you can add AUTHOR and TITLE, along with optional comments on the book. In addition to this, the user will be able to review a book in the wishlist by adding new comment and rating which will then delete the book from the wishlist and add to reviewed books.


The app also has a search function that allows the user to search for books based on either title or author. 

## Visualization of the completed app

<p align="center">
  <img src="ui-ReviewBooksTab.png" alt="Review Books" width="298"/>
  <img src="ui-WishListTab.png" alt="Wish-List" width="301"/>
  <img src="ui-FindBooksTab.png" alt="Find Books" width="302"/>
</p>

---

## Sequence Diagram
Below is a sequence diagram illustrating what happens when a user reviews a book when the app is connected to the REST-API.
![Sequence Diagram](/docs/release3/diagrams/resources/sequenceDiagram.png)

## Project Architecture

The project is buildt using maven and consists of four modules; `core`, `ui`, `persistence` and `springboot`. Each module is responsible for different part of the applications functionality,

Link to the individual modules can be found below.

![Structure Diagram](/docs/release3/diagrams/resources/structureDiagram3.png)

### _Core_
The core module handles the internal representation of bookbuzz, including books and lists of reviewed and wishlist books.
Read about the core module [here](core/readme.md)

### _UI_
The UI module manages the user interface, allowing users to interact with bookbuzz by getting books from local files and REST APIs.
Read about the ui module [here](ui/readme.md)

### _Persistence_
The persistence module is responsible for reading and writing bookbuzz data to a local JSON file.
Read about the persistence module [here](persistence/readme.md)

### _Springboot_
The Springboot module provides the REST API for bookbuzz.
Read about the springboot module [here](springboot/readme.md)

---

## Diagrams

Link to all diagrams related to the project [here](/docs/release3/diagrams/allDiagramsRelease3.md).

---

## User stories

### Overview of read books (us-1)

---
As an older person who enjoys reading, I want to have an overview of the books I have read and what I thought of them.
With this app I can easily recommend books to others.

The user needs to be able to have an overview of which books they have read, in addition to what they thought about the book. When reviewing a book, it is useful to be able to add a comment and place the book in a rating system.

### Important to be able to see

- An overview of all reviewed books
- The rating and comment associated with each book

### Important to be able to do

- Enter the title and author, as well as a comment and rating
- Search for reviewed books

---

### Book Reviewer (us-2)

---
As a book reviewer, I need a system for the books I have reviewed so I can share my thoughts with others. In addition, I want to be able to add books that I want to read and review, so I don't forget them.

### Important to be able to see

- Comments and ratings of reviewed books
- Books that are on a "wishlist"

### Important to be able to do

- Find previously reviewed books
- Add books that you wish to read

---

[< Return to gr2432](../readme.md)