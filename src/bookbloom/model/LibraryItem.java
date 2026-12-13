package bookbloom.model;

/**
 * Abstract parent class for items stored in the personal library.
 * The private fields demonstrate encapsulation.
 */
public abstract class LibraryItem {
    private int id;
    private String title;
    private String author;
    private String genre;

    public LibraryItem(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Subclasses provide their own display information.
     */
    public abstract String getDisplayInfo();
}
