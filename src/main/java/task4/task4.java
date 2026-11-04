public class task4 {
    public static void main(String[] args) {
        System.out.println("Searching for the student's number...");

        // Loop through all two-digit numbers (10 to 99)
        for (int num = 10; num <= 99; num++) {
            int tens = num / 10;
            int ones = num % 10;
            int reversed = (ones * 10) + tens;

            // Condition 1: Tens digit is half of ones digit
            // Condition 2: Reversed number is 36 greater than the original number
            if (ones == 2 * tens && (reversed - num == 36)) {
                System.out.println("Found the number: " + num);
                System.out.println("Tens digit: " + tens);
                System.out.println("Ones digit: " + ones);
                System.out.println("Reversed number: " + reversed);
            }
        }
    }
}