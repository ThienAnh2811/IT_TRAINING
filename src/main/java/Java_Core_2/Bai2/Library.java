package Java_Core_2.Bai2;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("==> Thêm sách thành công!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Thư viện chưa có sách!");
            return;
        }
        System.out.println("\nDanh sách sách:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void searchBookByTitle(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sách có tên \"" + title + "\"");
    }

    public void borrowBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isAvailable()) {
                    b.borrow();
                    System.out.println("==> Mượn sách thành công!");
                } else {
                    System.out.println("Sách đã được mượn!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy mã sách!");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isAvailable()) {
                    b.returnBook();
                    System.out.println("==> Trả sách thành công!");
                } else {
                    System.out.println("Sách chưa được mượn!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy mã sách!");
    }
}
