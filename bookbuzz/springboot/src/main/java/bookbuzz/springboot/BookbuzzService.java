public class BookbuzzService {

    private BookBuzz bookBuzz;
    private BookbuzzPersistence persistence;
    private Path filePath = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");

    /**
     * Initializes the BookBuzz service with a standard file path, 
     * a new persistence and an empty BookBuzz if nothing is saved.
     */
    public BookbuzzService(BookBuzz bookBuzz) {

        this.persistence = new BookbuzzPersistence();

        if (Files.exists(this.filePath)) {
            persistence.setPath(this.filePath);
        } else {
            Files.createDirectory(this.filePath);
            persistence.setPath(this.filePath);
        }

        if (persistence.loadBookbuzz() == null) {
            this.bookBuzz = new BookBuzz();
        } else {
            this.bookBuzz = persistence.loadBookbuzz();
        }

    }

    /**
     * Saves the current state of the BookBuzz to the save file
     */
    public void saveBookbuzz() {
        persistence.saveBookbuzz();
    }

    /**
     * Gets the saved BookBuzz from the save file
     */
    public BookBuzz loadBookbuzz() {
        return this.persistence.loadBookbuzz();
    }
    
}
