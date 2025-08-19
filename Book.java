public class Book {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private double price;
    private int year;
    private String genre;

    public Book(String title, String author, double userRating, int reviews, double price, int year, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public double getUserRating() {
        return this.userRating;
    }

    public int getReviews() {
        return this.reviews;
    }

    public double getPrice() {
        return this.price;
    }

    public int getYear() {
        return this.year;
    }

    public String getGenre() {
        return this.genre;
    }

    public String printDetails() {
        String details = "";
        details += "Title: " + this.title + "\n";
        details += "Author: " + this.author + "\n";
        details += "User Rating: " + this.userRating + "\n";
        details += "Reviews: " + this.reviews + "\n";
        details += "Price: $" + String.format("%.2f", this.price) + "\n";
        details += "Year: " + this.year + "\n";
        details += "Genre: " + this.genre + "\n";
        return details;
    }
}
