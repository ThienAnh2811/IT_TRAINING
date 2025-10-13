package Java_Core_2.Bai2;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xem danh sách sách");
            System.out.println("3. Tìm sách theo tên");
            System.out.println("4. Mượn sách");
            System.out.println("5. Trả sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.print("Nhập ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập tên sách: ");
                    String title = sc.nextLine();
                    System.out.print("Tác giả: ");
                    String author = sc.nextLine();
                    System.out.print("Loại sách (textbook/novel/other): ");
                    String type = sc.nextLine().toLowerCase();

                    switch (type) {
                        case "textbook" -> {
                            System.out.print("Môn học: ");
                            String subject = sc.nextLine();
                            lib.addBook(new TextBook(id, title, author, subject));
                        }
                        case "novel" -> {
                            System.out.print("Thể loại: ");
                            String genre = sc.nextLine();
                            lib.addBook(new Novel(id, title, author, genre));
                        }
                        default -> lib.addBook(new Book(id, title, author));
                    }
                }
                case 2 -> lib.displayBooks();
                case 3 -> {
                    System.out.print("Nhập tên sách cần tìm: ");
                    lib.searchBookByTitle(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("Nhập ID sách cần mượn: ");
                    lib.borrowBook(Integer.parseInt(sc.nextLine()));
                }
                case 5 -> {
                    System.out.print("Nhập ID sách cần trả: ");
                    lib.returnBook(Integer.parseInt(sc.nextLine()));
                }
                case 0 -> {
                    System.out.println("Thoát chương trình!");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
