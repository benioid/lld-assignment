import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BookService {

    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    public long countBooksByAuthor(String author) {
        long bookCount = 0;
        for (Book currentBook : this.books) {
            if (currentBook.getAuthor().equalsIgnoreCase(author)) {
                bookCount++;
            }
        }
        return bookCount;
    }

    public Set<String> getAllAuthors() {
        Set<String> authorSet = new HashSet<>();
        for (Book currentBook : this.books) {
            authorSet.add(currentBook.getAuthor());
        }
        return authorSet;
    }

    public List<String> getBooksByAuthor(String author) {
        List<String> bookTitles = new ArrayList<>();
        for (Book currentBook : this.books) {
            if (currentBook.getAuthor().equalsIgnoreCase(author)) {
                bookTitles.add(currentBook.getTitle());
            }
        }
        return bookTitles;
    }

    public List<Book> getBooksByRating(double rating) {
        List<Book> matchingBooks = new ArrayList<>();
        for (Book currentBook : this.books) {
            if (currentBook.getUserRating() == rating) {
                matchingBooks.add(currentBook);
            }
        }
        return matchingBooks;
    }

    public Map<String, Double> getBookPricesByAuthor(String author) {
        Map<String, Double> titlePriceMap = new HashMap<>();
        for (Book currentBook : this.books) {
            if (currentBook.getAuthor().equalsIgnoreCase(author)) {
                titlePriceMap.put(currentBook.getTitle(), currentBook.getPrice());
            }
        }
        return titlePriceMap;
    }
}
