package Basicsexercise;

import java.util.Scanner;

public class Q9 {

    // Function to calculate GCD using the Euclidean Algorithm
    public static int findGCD(int a, int b) {
        // Convert negative numbers to positive, as GCD is always positive
        a = Math.abs(a);
        b = Math.abs(b);

        // Repeat until the remainder (b) becomes 0
        while (b != 0) {
            int temp = b;
            b = a % b; // Remainder of a divided by b
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input from the user
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        // Calling the GCD function
        int gcd = findGCD(num1, num2);

        // Printing the result
        System.out.println("The GCD of " + num1 + " and " + num2 + " is: " + gcd);

        scanner.close();
    }
}