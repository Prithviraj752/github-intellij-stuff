import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number (n): ");
        int n = scanner.nextInt();

        printSumOfOdds(n);

        scanner.close();
    }

    public static void printSumOfOdds(int n) {
        if (n < 1) {
            System.out.println("Sum of odd numbers: 0");
            return;
        }

        long count = (n + 1L) / 2;
        long total = count * count;

        System.out.println("Sum of odd numbers from 1 to " + n + " is: " + total);
    }
}