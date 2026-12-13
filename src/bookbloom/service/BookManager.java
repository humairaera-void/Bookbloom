package bookbloom.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import bookbloom.model.Book;

/**
 * Handles the application's book collection and business rules.
 * ArrayList is the requested runtime data structure.
 */
public class BookManager {
    private final ArrayList<Book> books;
    private int nextId;

    public BookManager() {
        books = new ArrayList<Book>();
        nextId = 1;
    }

    public Book addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    public boolean updateBook(int id, Book updatedBook) {
        Book existing = getBookById(id);
        if (existing == null) {
            return false;
        }
        existing.copyDetailsFrom(updatedBook);
        return true;
    }

    public boolean deleteBook(int id) {
        Book book = getBookById(id);
        if (book == null) {
            return false;
        }
        books.remove(book);
        return true;
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }

    public ArrayList<Book> searchAndFilter(String query, String genre, String status) {
        ArrayList<Book> result = new ArrayList<Book>();
        String searchText = query == null ? "" : query.trim().toLowerCase();

        for (Book book : books) {
            boolean matchesText = searchText.isEmpty()
                    || book.getTitle().toLowerCase().contains(searchText)
                    || book.getAuthor().toLowerCase().contains(searchText);

            boolean matchesGenre = genre == null || "All Genres".equals(genre)
                    || book.getGenre().equalsIgnoreCase(genre);

            boolean matchesStatus = status == null || "All Statuses".equals(status)
                    || book.getStatus().equalsIgnoreCase(status);

            if (matchesText && matchesGenre && matchesStatus) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * If both filters are selected, a book must match both tags.
     * "Any Mood" and "Any Season" act as optional filters.
     */
    public ArrayList<Book> getRecommendations(String mood, String season) {
        ArrayList<Book> result = new ArrayList<Book>();

        for (Book book : books) {
            boolean moodMatches = mood == null || "Any Mood".equals(mood)
                    || book.getMood().equalsIgnoreCase(mood);
            boolean seasonMatches = season == null || "Any Season".equals(season)
                    || book.getSeason().equalsIgnoreCase(season);

            if (moodMatches && seasonMatches) {
                result.add(book);
            }
        }
        return result;
    }

    public int countByStatus(String status) {
        int count = 0;
        for (Book book : books) {
            if (book.getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count;
    }

    public int getTotalBooks() {
        return books.size();
    }

    public int getCompletedThisMonth() {
        int count = 0;
        YearMonth currentMonth = YearMonth.now();

        for (Book book : books) {
            if ("Completed".equals(book.getStatus()) && isValidDate(book.getCompletionDate())) {
                try {
                    if (YearMonth.from(LocalDate.parse(book.getCompletionDate())).equals(currentMonth)) {
                        count++;
                    }
                } catch (DateTimeParseException exception) {
                    // Ignore invalid dates; the form normally prevents them.
                }
            }
        }
        return count;
    }

    public int getCompletedThisYear() {
        int count = 0;
        int currentYear = LocalDate.now().getYear();

        for (Book book : books) {
            if ("Completed".equals(book.getStatus()) && isValidDate(book.getCompletionDate())) {
                try {
                    if (LocalDate.parse(book.getCompletionDate()).getYear() == currentYear) {
                        count++;
                    }
                } catch (DateTimeParseException exception) {
                    // Ignore invalid dates.
                }
            }
        }
        return count;
    }

    public Map<String, Integer> getGenreCounts() {
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        for (Book book : books) {
            String genre = book.getGenre();
            Integer current = counts.get(genre);
            counts.put(genre, current == null ? 1 : current + 1);
        }
        return counts;
    }

    public ArrayList<String> getGenres() {
        ArrayList<String> genres = new ArrayList<String>();
        for (Book book : books) {
            if (!genres.contains(book.getGenre())) {
                genres.add(book.getGenre());
            }
        }
        return genres;
    }

    public static String getSuggestedGenreForMood(String mood) {
        if ("Comfort".equals(mood)) {
            return "Feel-good Fiction";
        } else if ("Mystery".equals(mood)) {
            return "Mystery / Thriller";
        } else if ("Adventure".equals(mood)) {
            return "Adventure / Fantasy";
        } else if ("Emotional".equals(mood)) {
            return "Literary Fiction";
        } else if ("Happy".equals(mood)) {
            return "Contemporary Fiction";
        } else if ("Thoughtful".equals(mood)) {
            return "Literary Fiction";
        } else if ("Dark".equals(mood)) {
            return "Psychological Thriller";
        }
        return "Choose a mood to see a genre idea";
    }

    public static String getSuggestedGenreForSeason(String season) {
        if ("Winter".equals(season)) {
            return "Cozy Mystery";
        } else if ("Summer".equals(season)) {
            return "Adventure";
        } else if ("Autumn".equals(season)) {
            return "Psychological Thriller";
        } else if ("Spring".equals(season)) {
            return "Feel-good Fiction";
        }
        return "Choose a season to see a genre idea";
    }

    private boolean isValidDate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        try {
            LocalDate.parse(value.trim());
            return true;
        } catch (DateTimeParseException exception) {
            return false;
        }
    }
}
