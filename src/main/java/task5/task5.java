import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter height (at least 2): ");
        int height = scanner.nextInt();

        System.out.print("Enter width (at least 2): ");
        int width = scanner.nextInt();

        if (height < 2 || width < 2) {
            System.out.println("Error: Both height and width must be at least 2.");
        } else {
            // Loop through each row
            for (int i = 0; i < height; i++) {
                // Loop through each column in the current row
                for (int j = 0; j < width; j++) {
                    // Print '*' if it's on the border (first/last row or first/last column)
                    if (i == 0 || i == height - 1 || j == 0 || j == width - 1) {
                        System.out.print("*");
                    } else {
                        // Print a space for the inside of the rectangle
                        System.out.print(" ");
                    }
                }
                // Move to the next line after printing a full row
                System.out.println();
            }
        }

        scanner.close();
    }
}