import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Chức năng không hợp lệ!");
            }
        }
    }

    static void showMenu() {
        System.out.println("Quản lý điểm sinh viên");
        System.out.println("1. Nhập danh sách sinh viên");
        System.out.println("2. Hiển thị danh sách sinh viên");
        System.out.println("3. Tìm kiếm sinh viên theo học lực");
        System.out.println("4. Sắp xếp theo học lực giảm dần");
        System.out.println("5. Thoát");
        System.out.print("Mời lựa chọn: ");
    }

    static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập sinh viên thứ " + (i + 1));
            System.out.print("Nhập mã sinh viên: ");
            String id = scanner.nextLine();
            System.out.print("Nhập họ tên: ");
            String name = scanner.nextLine();
            System.out.print("Nhập điểm TB: ");
            double score = scanner.nextDouble();
            scanner.nextLine();
            students.add(new Student(id, name, score));
        }
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.println("Danh sách sinh viên:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    static void searchByRank() {
        System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
        String rank = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.getRank().equals(rank)) {
                System.out.println(s);
            }
        }
        if (!found) {
            System.out.println("Ko tìm thấy sinh viên");
        }
    }

}
