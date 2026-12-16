import java.util.Scanner;

public class Q1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();

        System.out.print("Enter the third number: ");
        double num3 = scanner.nextDouble();

        printAverage(num1, num2, num3);

        scanner.close();
    }

    public static void printAverage(double a, double b, double c) {
        double average = (a + b + c) / 3.0;
        System.out.printf("The average is: %.2f%n", average);
    }
}