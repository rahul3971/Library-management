import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Library {
    private HashMap<String, Book> books = new HashMap<>();
    private HashMap<String, Student> students = new HashMap<>();

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Book with ID " + book.getId() + " already exists.");
        }
        books.put(book.getId(), book);
    }

    public void registerStudent(Student student) {
        if (students.containsKey(student.getStudentId())) {
            throw new IllegalArgumentException("Student with ID " + student.getStudentId() + " already exists.");
        }
        students.put(student.getStudentId(), student);
    }

    public Student login(String studentId, String password) {
        Student student = students.get(studentId);
        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }

    public void borrowBook(String bookId, String studentId) {
        Book book = books.get(bookId);
        Student student = students.get(studentId);
        if (book == null) {
            throw new IllegalArgumentException("Book with ID " + bookId + " does not exist.");
        }
        if (student == null) {
            throw new IllegalArgumentException("Student with ID " + studentId + " does not exist.");
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is not available for borrowing.");
        }
        book.borrow(studentId);
        System.out.println(studentId + " borrowed " + book.getTitle() + ". Due date: " + book.getDueDate());
    }

    public void returnBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Book with ID " + bookId + " does not exist.");
        }
        if (book.isAvailable()) {
            throw new IllegalStateException("Book is already available.");
        }
        book.returned();
        System.out.println("Book returned successfully.");
    }

    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchByGenre(String genre) {
        List<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getGenre().toLowerCase().contains(genre.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> listBorrowedBooks(String studentId) {
        List<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (!book.isAvailable() && studentId.equals(book.getBorrowerId())) {
                borrowedBooks.add(book);
            }
        }
        return borrowedBooks;
    }

    public List<Book> listOverdueBooks() {
        List<Book> overdueBooks = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Book book : books.values()) {
            if (!book.isAvailable() && book.getDueDate() != null && book.getDueDate().isBefore(today)) {
                overdueBooks.add(book);
            }
        }
        return overdueBooks;
    }

    public double calculateFines(String studentId) {
        double fine = 0.0;
        LocalDate today = LocalDate.now();
        for (Book book : books.values()) {
            if (!book.isAvailable() && studentId.equals(book.getBorrowerId()) && book.getDueDate() != null && book.getDueDate().isBefore(today)) {
                long daysOverdue = ChronoUnit.DAYS.between(book.getDueDate(), today);
                fine += daysOverdue * 2.0; // ₹2 per day
            }
        }
        return fine;
    }
}
