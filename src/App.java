import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        // Nhập hai số nguyên a, b
        System.out.print("Enter a: ");
        int a = input.nextInt();

        System.out.print("Enter b: ");
        int b = input.nextInt();

        // Đưa về giá trị tuyệt đối
        a = Math.abs(a);
        b = Math.abs(b);

        // Xử lý các trường hợp đặc biệt
        if (a == 0 && b == 0) {
            System.out.println("No greatest common factor");
        } else if (a == 0) {
            System.out.println("Greatest common factor: " + b);
        } else if (b == 0) {
            System.out.println("Greatest common factor: " + a);
        } else {
            // Tìm GCD theo thuật toán trừ dần
            while (a != b) {
                if (a > b) {
                    a = a - b;
                } else {
                    b = b - a;
                }
            }
            System.out.println("Greatest common factor: " + a);
        }

        input.close();
    }
}
