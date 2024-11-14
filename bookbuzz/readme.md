# Review app - BookBuzz

We have taken inspiration from the app Letterboxd, but instead chosen to focus on reviews of books instead of movies.
The purpose of the app is to give you an overview of the books you have read and the ones you want to read.
This allows you to keep track of books you want to recommend to others and find books that others have previously recommended to you!
The main focus is to add your own review of the book you have read; add a book with TITLE, AUTHOR, and COMMENT. You should also be able to rate the book from 1 to 5 stars.
The app will have a separate function that allows you to add books you want to read in a dedicated list, where you can add AUTHOR and TITLE, along with optional comments on the book.
The user should be able to search for books within each list.
The app should be able to remember and store the user’s data.

## Visualization of the completed app

### MyBooks page

![alt text](endProduct1.png)

### ReadList page

![alt text](endProduct2.png)

---
## Project Architecture

The project has four modules; `core`, `ui`, `persistence` and `springboot`. 

### _Core_
The core module is responsible for the internal representation of the cookbook and recipe objects.
Read about the core module [here](core/readme.md)

### _UI_
The ui module is responsible for the user interface, it is able to fetch cookboos from local files and Rest API's.
Read about the ui module [here](ui/readme.md)

### _Persistence_
The persistence module is responsible for reading and writing the cookbook to a local json file.
Read about the persistence module [here](persistence/readme.md)

### _Springboot_
The springboot module is responsible for the REST API.
Read about the springboot module [here](springboot/readme.md)

---

# Userhistory

## Overview of read books (us-1)

As an older person who enjoys reading, I want to have an overview of the books I have read and what I thought of them.
With this app I can easily recommend books to others.

The user needs to be able to have an overview of which books they have read, in addition to what they thought about the book. When reviewing a book, it is useful to be able to add a comment and place the book in a rating system.

### Important to be able to see

- An overview of all reviewed books
- The rating and comment associated with each book

### Important to be able to do

- Enter the title and author, as well as a comment and rating
- Search for reviewed books

## Book Reviewer (us-2)

As a book reviewer, I need a system for the books I have reviewed so I can share my thoughts with others. In addition, I want to be able to add books that I want to read and review, so I don't forget them.

### Important to be able to see

- Comments and ratings of reviewed books
- Books that are on a "wishlist"

### Important to be able to do

- Find previously reviewed books
- Add books that you wish to read
