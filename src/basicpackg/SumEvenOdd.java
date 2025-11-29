package basicpackg;

import java.util.Scanner;

public class SumEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user how many numbers they want to enter
        System.out.print("Enter how many numbers you want to input: ");
        int size = sc.nextInt();

        int evenSum = 0;
        int oddSum = 0;

        // Read numbers and calculate sums
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenSum += num; // add to even sum
            } else {
                oddSum += num;  // add to odd sum
            }
        }

        // Display results
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}
