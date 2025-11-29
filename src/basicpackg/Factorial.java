package basicpackg;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();  // user input

        int fact = 1;  // variable to store factorial
        if (num < 0) {
            System.out.println("Factorial is not possible for negative numbers.");
        } else {
        // loop from 1 to num
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + num + " is: " + fact);
    }
  }
}