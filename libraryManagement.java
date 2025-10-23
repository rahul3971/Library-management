import java.util.List;

public class libraryManagement {
    public static void main(String[] args) {
        Library lib = new Library();

        // Add books with enhanced details
        try {
            lib.addBook(new Book("Java Programming", "B001", "James Gosling", "Programming", 1995));
            lib.addBook(new Book("Data Structures", "B002", "Robert Lafore", "Computer Science", 2002));
            lib.addBook(new Book("Clean Code", "B003", "Robert C. Martin", "Programming", 2008));
            lib.addBook(new Book("The Great Gatsby", "B004", "F. Scott Fitzgerald", "Fiction", 1925));
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }

        // Register students with enhanced details
        try {
            lib.registerStudent(new Student("Rahul", "S001", "rahul@example.com", "1234567890", "password123"));
            lib.registerStudent(new Student("Alice", "S002", "alice@example.com", "0987654321", "alicepass"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error registering student: " + e.getMessage());
        }

        // Login demo
        Student loggedInStudent = lib.login("S001", "password123");
        if (loggedInStudent != null) {
            System.out.println("Login successful: " + loggedInStudent.getName());
        } else {
            System.out.println("Login failed.");
        }

        // Borrow book
        try {
            lib.borrowBook("B001", "S001");
        } catch (Exception e) {
            System.out.println("Error borrowing book: " + e.getMessage());
        }

        // Search books
        System.out.println("Books by title 'Java':");
        List<Book> javaBooks = lib.searchByTitle("Java");
        for (Book book : javaBooks) {
            System.out.println(book);
        }

        System.out.println("Books by author 'Robert':");
        List<Book> robertBooks = lib.searchByAuthor("Robert");
        for (Book book : robertBooks) {
            System.out.println(book);
        }

        System.out.println("Books in genre 'Programming':");
        List<Book> programmingBooks = lib.searchByGenre("Programming");
        for (Book book : programmingBooks) {
            System.out.println(book);
        }

        // List borrowed books
        System.out.println("Books borrowed by S001:");
        List<Book> borrowedBooks = lib.listBorrowedBooks("S001");
        for (Book book : borrowedBooks) {
            System.out.println(book);
        }

        // Calculate fines (assuming some books are overdue - in real scenario, this would depend on current date)
        double fine = lib.calculateFines("S001");
        System.out.println("Fine for S001: $" + fine);

        // List overdue books
        System.out.println("Overdue books:");
        List<Book> overdueBooks = lib.listOverdueBooks();
        for (Book book : overdueBooks) {
            System.out.println(book);
        }

        // Return book
        try {
            lib.returnBook("B001");
        } catch (Exception e) {
            System.out.println("Error returning book: " + e.getMessage());
        }

        // Try to borrow again
        try {
            lib.borrowBook("B001", "S002");
        } catch (Exception e) {
            System.out.println("Error borrowing book: " + e.getMessage());
        }
    }
}
