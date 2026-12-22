package Basics;

public class Q6 {
    public static void main(String[] args) {
        int count = 1;

        do {
            System.out.println("Running infinite loop... iteration: " + count);
            count++;
        } while (true); // Condition is always true, so the loop never stops
    }
}