import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo đối tượng Scanner để đọc dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        // Khai báo và yêu cầu người dùng nhập giá trị cho biến
        System.out.print("Nhập số thứ nhất (firstNumber): ");
        int firstNumber = scanner.nextInt();

        System.out.print("Nhập số thứ hai (secondNumber): ");
        int secondNumber = scanner.nextInt();

        // In dấu phân cách kết quả
        System.out.println("\n--- Kết quả ---");

        // In giá trị 2 biến
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);

        // Thực hiện các phép toán và in trực tiếp ra màn hình
        System.out.println("Tổng = " + (firstNumber + secondNumber));
        System.out.println("Hiệu = " + (firstNumber - secondNumber));
        System.out.println("Tích = " + (firstNumber * secondNumber));

        // Tính thương và phần dư
        System.out.println("Thương = " + (firstNumber / secondNumber));
        System.out.println("Phần dư = " + (firstNumber % secondNumber));

        // Đóng scanner
        scanner.close();
    }
}