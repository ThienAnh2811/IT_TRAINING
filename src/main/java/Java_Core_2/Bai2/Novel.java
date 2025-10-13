package Java_Core_2.Bai2;

public class Novel extends Book {
    private String genre;

    public Novel(int id, String title, String author, String genre) {
        super(id, title, author);
        this.genre = genre;
    }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Borrowed";
        return String.format("[Novel] [%d] %s - %s - Genre: %s - %s",
                id, title, author, genre, status);
    }
}
