package basicpackg;

import java.util.Scanner;

public class AverageOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;  // To store the sum of numbers
        int number;

        System.out.println("Enter 10 integers:");

        // Take 10 integers from user
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter number " + i + ": ");
            number = sc.nextInt();
            sum += number; // add each number to sum
        }

        // Calculate average (use double for decimal result)
        double average = sum / 10.0;

        // Display average
        System.out.println("The average of the 10 numbers is: " + average);
    }
}
