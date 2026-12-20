import java.util.Scanner;

public class Q4 {

    // Function to calculate and return the circumference
    public static double getCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        double circumference = getCircumference(radius);
        System.out.println("The circumference of the circle is: " + circumference);

        sc.close();
    }
}
