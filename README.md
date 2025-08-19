# Amazon Bestseller Book Database

A Java console application for analyzing and querying Amazon's top 50 bestselling books dataset (2009-2019). This interactive tool provides various search and analysis capabilities for exploring book data.

## 📚 Features

The application provides six main query operations:

1. **Author Book Count** - Count total books by a specific author
2. **Author Directory** - Display all unique authors in the dataset
3. **Author Bibliography** - List all book titles by a specific author
4. **Rating Filter** - Find books matching a specific user rating
5. **Author Price List** - Show book names and prices for a specific author
6. **Complete Catalog** - Display detailed information for all books (limited to first 50)

## 🗃️ Dataset

- **Source File**: `bestsellers with categories.csv`
- **Data Source**: [Amazon Top 50 Bestselling Books 2009-2019 (Kaggle)](https://www.kaggle.com/sootersaalu/amazon-top-50-bestselling-books-2009-2019)
- **Fields**: Title, Author, User Rating, Reviews, Price, Year, Genre

## 🚀 Quick Start

### Prerequisites
- Java 8 or higher
- Terminal/Command Prompt

### Running the Application

1. **Compile all Java files:**
   ```bash
   javac *.java
   ```

2. **Run with default dataset:**
   ```bash
   java Main
   ```

3. **Run with custom CSV file:**
   ```bash
   java Main path/to/your/dataset.csv
   ```

## 📂 Project Structure

```
├── Main.java           # Application entry point and user interface
├── Book.java           # Book data model with properties and methods
├── BookService.java    # Business logic and query operations
├── DatasetReader.java  # CSV file parsing and data loading
└── bestsellers with categories.csv  # Default dataset
```

## 💻 Usage Example

```
Dataset loaded: 550 records
Choose option:
1. Total number of books by an author
2. List all authors
3. Names of all the books by an author
4. Books with a given user rating
5. Names and prices of all books by an author
6. Print details of all books (first 50)
0. Exit

> 1
Enter author name:
> Stephen King
3

Press Enter to continue...
```

## 🔧 Architecture

- **Model**: `Book.java` - Represents individual book records
- **Service**: `BookService.java` - Implements query logic and data operations
- **Data Access**: `DatasetReader.java` - Handles CSV parsing and data loading
- **Presentation**: `Main.java` - Manages user interaction and console interface

## 📋 System Requirements

- **Java Version**: 8 or higher
- **Memory**: Minimal (dataset fits entirely in memory)
- **Storage**: ~50KB for dataset file
