import java.util.*;

public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "bestsellers with categories.csv";
        List<Book> bookList = DatasetReader.readBooks(filePath);
        BookService service = new BookService(bookList);
        Scanner scanner = new Scanner(System.in);
        
        boolean running = true;
        while (running) {
            displayMenu(bookList.size());
            String userChoice = scanner.nextLine().trim();
            
            if (userChoice.equals("0")) {
                running = false;
                continue;
            }
            
            handleUserChoice(userChoice, service, scanner, bookList);
            
            System.out.println("Press Enter to continue...");
            scanner.nextLine();
        }
        
        scanner.close();
    }
    
    private static void displayMenu(int recordCount) {
        System.out.println("Dataset loaded: " + recordCount + " records");
        System.out.println("Choose option:");
        System.out.println("1. Total number of books by an author");
        System.out.println("2. List all authors");
        System.out.println("3. Names of all the books by an author");
        System.out.println("4. Books with a given user rating");
        System.out.println("5. Names and prices of all books by an author");
        System.out.println("6. Print details of all books (first 50)");
        System.out.println("0. Exit");
    }
    
    private static void handleUserChoice(String choice, BookService service, Scanner scanner, List<Book> bookList) {
        switch (choice) {
            case "1":
                handleCountBooksByAuthor(service, scanner);
                break;
            case "2":
                handleListAllAuthors(service);
                break;
            case "3":
                handleGetBooksByAuthor(service, scanner);
                break;
            case "4":
                handleGetBooksByRating(service, scanner);
                break;
            case "5":
                handleGetBookPricesByAuthor(service, scanner);
                break;
            case "6":
                handlePrintAllBooks(bookList);
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
    }
    
    private static void handleCountBooksByAuthor(BookService service, Scanner scanner) {
        System.out.println("Enter author name:");
        String authorName = scanner.nextLine();
        long bookCount = service.countBooksByAuthor(authorName);
        System.out.println(bookCount);
    }
    
    private static void handleListAllAuthors(BookService service) {
        Set<String> authorSet = service.getAllAuthors();
        for (String authorName : authorSet) {
            System.out.println(authorName);
        }
    }
    
    private static void handleGetBooksByAuthor(BookService service, Scanner scanner) {
        System.out.println("Enter author name:");
        String authorName = scanner.nextLine();
        List<String> bookTitles = service.getBooksByAuthor(authorName);
        for (String title : bookTitles) {
            System.out.println(title);
        }
    }
    
    private static void handleGetBooksByRating(BookService service, Scanner scanner) {
        System.out.println("Enter rating (e.g. 4.7):");
        String ratingInput = scanner.nextLine();
        double targetRating = 0.0;
        
        try {
            targetRating = Double.parseDouble(ratingInput);
        } catch (NumberFormatException exception) {
            // Use default value of 0.0
        }
        
        List<Book> matchingBooks = service.getBooksByRating(targetRating);
        for (Book book : matchingBooks) {
            System.out.println(book.printDetails());
        }
    }
    
    private static void handleGetBookPricesByAuthor(BookService service, Scanner scanner) {
        System.out.println("Enter author name:");
        String authorName = scanner.nextLine();
        Map<String, Double> bookPrices = service.getBookPricesByAuthor(authorName);
        
        for (Map.Entry<String, Double> entry : bookPrices.entrySet()) {
            System.out.printf("%s : $%.2f\n", entry.getKey(), entry.getValue());
        }
    }
    
    private static void handlePrintAllBooks(List<Book> bookList) {
        int maxBooks = Math.min(bookList.size(), 50);
        for (int index = 0; index < maxBooks; index++) {
            System.out.println(bookList.get(index).printDetails());
        }
    }
}
