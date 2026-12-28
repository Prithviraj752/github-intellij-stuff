package Arrays;

import java.util.Arrays;

public class Array4{
    public static void main(String[] args) {
        // 1. Declare and initialize with values
        int[] numbers = {10, 20, 30, 40, 50};

        // 2. Access and modify elements (0-based index)
        System.out.println("First element: " + numbers[0]); // 10
        numbers[1] = 25; // Changes 20 to 25

        // 3. Get the length of the array
        System.out.println("Array length: " + numbers.length); // 5

        // 4. Loop through the array
        System.out.print("Elements: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 5. Declare an empty array of a fixed size
        String[] fruits = new String[3];
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Cherry";

        // Print the entire array easily using java.util.Arrays
        System.out.println("Fruits: " + Arrays.toString(fruits));
    }
}
