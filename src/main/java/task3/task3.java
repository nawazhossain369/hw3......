import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer N (0 to 12): ");
        int n = scanner.nextInt();

        if (n < 0 || n > 12) {
            System.out.println("Error: Please enter an integer between 0 and 12, inclusive.");
        } else {
            long factorial = 1;

            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }

            System.out.println("Factorial: " + factorial);
        }

        scanner.close();
    }
}