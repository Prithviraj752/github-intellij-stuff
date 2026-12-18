import java.util.Scanner;

public class Q3 {

    // Function to return the greater of two numbers
    public static int getGreater(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        int greater = getGreater(num1, num2);
        System.out.println("The greater number is: " + greater);

        sc.close();
    }
}