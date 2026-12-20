package Basics;

import java.util.Scanner;

public class Q5 {

    /**
     * Checks if a person is eligible to vote.
     *
     * @param age the person's age
     * @return true if age is greater than 18, false otherwise
     */
    public static boolean isEligibleToVote(int age) {
        return age > 18;
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        if (isEligibleToVote(age)) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }

        scanner.close();
    }
}