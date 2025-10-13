package Java_Core_2.Bai2;

public class Book {
    protected int id;
    protected String title;
    protected String author;
    protected boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // Mặc định là có sẵn
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }

    public void borrow() { isAvailable = false; }
    public void returnBook() { isAvailable = true; }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Borrowed";
        return String.format("[%d] %s - %s - %s", id, title, author, status);
    }
}
