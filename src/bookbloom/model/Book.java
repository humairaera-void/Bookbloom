package bookbloom.model;

/**
 * Book is a LibraryItem. It adds reading progress and journal information.
 */
public class Book extends LibraryItem {
    private String status;
    private String startDate;
    private String completionDate;
    private String mood;
    private String season;
    private String review;
    private String favoriteQuote;
    private String favoriteCharacter;
    private int rating;

    public Book(String title, String author, String genre) {
        super(title, author, genre);
        this.status = "Want to Read";
        this.startDate = "";
        this.completionDate = "";
        this.mood = "None";
        this.season = "None";
        this.review = "";
        this.favoriteQuote = "";
        this.favoriteCharacter = "";
        this.rating = 0;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(String completionDate) {
        this.completionDate = completionDate;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public String getFavoriteQuote() {
        return favoriteQuote;
    }

    public void setFavoriteQuote(String favoriteQuote) {
        this.favoriteQuote = favoriteQuote;
    }

    public String getFavoriteCharacter() {
        return favoriteCharacter;
    }

    public void setFavoriteCharacter(String favoriteCharacter) {
        this.favoriteCharacter = favoriteCharacter;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 0) {
            this.rating = 0;
        } else if (rating > 5) {
            this.rating = 5;
        } else {
            this.rating = rating;
        }
    }

    /**
     * Copies editable details from another Book while keeping this book's ID.
     */
    public void copyDetailsFrom(Book other) {
        setTitle(other.getTitle());
        setAuthor(other.getAuthor());
        setGenre(other.getGenre());
        setStatus(other.getStatus());
        setStartDate(other.getStartDate());
        setCompletionDate(other.getCompletionDate());
        setMood(other.getMood());
        setSeason(other.getSeason());
        setReview(other.getReview());
        setFavoriteQuote(other.getFavoriteQuote());
        setFavoriteCharacter(other.getFavoriteCharacter());
        setRating(other.getRating());
    }

    /**
     * Polymorphism: Book provides its own implementation of getDisplayInfo().
     */
    @Override
    public String getDisplayInfo() {
        return getTitle() + " by " + getAuthor() + " [" + status + "]";
    }
}
