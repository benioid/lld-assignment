import java.io.*;
import java.util.*;

public class DatasetReader {
    public static List<Book> readBooks(String path) {
        List<Book> bookCollection = new ArrayList<>();
        String[] possibleFiles = {"data.csv", "bestsellers with categories.csv", "bestsellers.csv", "books.csv", path};
        String selectedFile = null;
        
        for (String filename : possibleFiles) {
            if (filename != null) {
                File file = new File(filename);
                if (file.exists() && file.isFile()) {
                    selectedFile = filename;
                    break;
                }
            }
        }
        
        if (selectedFile == null) {
            File pathFile = new File(path);
            if (pathFile.exists() && pathFile.isFile()) {
                selectedFile = path;
            }
        }
        
        if (selectedFile == null) {
            return bookCollection;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                return bookCollection;
            }
            
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                List<String> columns = parseLine(currentLine);
                if (columns.size() >= 7) {
                    String bookTitle = columns.get(0).trim();
                    String bookAuthor = columns.get(1).trim();
                    double rating = parseDoubleWithDefault(columns.get(2).trim(), 0.0);
                    int reviewCount = parseIntWithDefault(columns.get(3).trim(), 0);
                    double bookPrice = parseDoubleWithDefault(columns.get(4).replaceAll("\\$", "").trim(), 0.0);
                    int publicationYear = parseIntWithDefault(columns.get(5).trim(), 0);
                    String bookGenre = columns.get(6).trim();
                    
                    Book newBook = new Book(bookTitle, bookAuthor, rating, reviewCount, bookPrice, publicationYear, bookGenre);
                    bookCollection.add(newBook);
                }
            }
        } catch (IOException exception) {
            // Handle IOException silently
        }
        
        return bookCollection;
    }

    private static double parseDoubleWithDefault(String value, double defaultValue) {
        try {
            if (value.isEmpty()) {
                return defaultValue;
            }
            return Double.parseDouble(value);
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }

    private static int parseIntWithDefault(String value, int defaultValue) {
        try {
            if (value.isEmpty()) {
                return defaultValue;
            }
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }

    private static List<String> parseLine(String csvLine) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean withinQuotes = false;
        
        for (int position = 0; position < csvLine.length(); position++) {
            char character = csvLine.charAt(position);
            
            if (character == '"') {
                if (withinQuotes && position + 1 < csvLine.length() && csvLine.charAt(position + 1) == '"') {
                    currentField.append('"');
                    position++;
                } else {
                    withinQuotes = !withinQuotes;
                }
            } else if (character == ',' && !withinQuotes) {
                fields.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(character);
            }
        }
        
        fields.add(currentField.toString());
        return fields;
    }
}
