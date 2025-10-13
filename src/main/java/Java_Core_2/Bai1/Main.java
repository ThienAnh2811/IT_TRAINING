package Java_Core_2.Bai1;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm sinh viên điểm cao nhất");
            System.out.println("5. Tìm sinh viên điểm thấp nhất");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> inputStudents();
                case 2 -> printStudents();
                case 3 -> calcAverage();
                case 4 -> findMax();
                case 5 -> findMin();
                case 0 -> {
                    System.out.println("Kết thúc chương trình!");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void inputStudents() {
        System.out.print("Nhập số sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());
        students.clear();

        for (int i = 0; i < n; i++) {
            System.out.printf("SV %d: Tên = ", i + 1);
            String name = sc.nextLine();

            System.out.print("Điểm = ");
            double score = Double.parseDouble(sc.nextLine());

            students.add(new Student(name, score));
        }
        System.out.println("=> Nhập danh sách sinh viên thành công!");
    }

    private static void printStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("\n=== DANH SÁCH SINH VIÊN ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void calcAverage() {
        if (students.isEmpty()) {
            System.out.println("Chưa có sinh viên!");
            return;
        }
        double sum = 0;
        for (Student s : students) {
            sum += s.getScore();
        }
        double avg = sum / students.size();
        System.out.printf("Điểm trung bình cả lớp: %.2f%n", avg);
    }

    private static void findMax() {
        if (students.isEmpty()) {
            System.out.println("Chưa có sinh viên!");
            return;
        }
        Student max = students.get(0);
        for (Student s : students) {
            if (s.getScore() > max.getScore()) {
                max = s;
            }
        }
        System.out.println("Sinh viên có điểm cao nhất: " + max);
    }

    private static void findMin() {
        if (students.isEmpty()) {
            System.out.println("Chưa có sinh viên!");
            return;
        }
        Student min = students.get(0);
        for (Student s : students) {
            if (s.getScore() < min.getScore()) {
                min = s;
            }
        }
        System.out.println("Sinh viên có điểm thấp nhất: " + min);
    }
}
