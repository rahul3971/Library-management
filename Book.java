import java.time.LocalDate;

class Book {
    private String title;
    private String id;
    private String author;
    private String genre;
    private int publicationYear;
    private boolean available = true;
    private LocalDate dueDate;
    private String borrowerId;

    public Book(String title, String id, String author, String genre, int publicationYear) {
        this.title = title;
        this.id = id;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        return available;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public void borrow(String borrowerId) {
        this.available = false;
        this.borrowerId = borrowerId;
        this.dueDate = LocalDate.now().plusDays(14); // 14 days loan period
    }

    public void returned() {
        this.available = true;
        this.borrowerId = null;
        this.dueDate = null;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", id='" + id + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", publicationYear=" + publicationYear +
                ", available=" + available +
                ", dueDate=" + dueDate +
                ", borrowerId='" + borrowerId + '\'' +
                '}';
    }
}
