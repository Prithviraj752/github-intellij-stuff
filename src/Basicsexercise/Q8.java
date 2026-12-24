package Basicsexercise;

import java.util.Scanner;

public class Q8 {

    // Function to calculate x raised to the power of n
    public static double calculatePower(double x, int n) {
        double result = 1;

        // Handle negative exponents
        int exponent = Math.abs(n);

        for (int i = 0; i < exponent; i++) {
            result *= x;
        }

        // If n is negative, return 1 / result
        if (n < 0) {
            return 1.0 / result;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base number (x): ");
        double x = scanner.nextDouble();

        System.out.print("Enter the exponent (n): ");
        int n = scanner.nextInt();

        double answer = calculatePower(x, n);

        System.out.println(x + " raised to the power of " + n + " is: " + answer);

        scanner.close();
    }
}
