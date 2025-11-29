package basicpackg;

import java.util.Scanner;

public class PalindromeNumCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();      // Input from user
        int originalNum = num;       // Store original number to compare later
        int rev = 0;                 // To store reversed number
        
        // Reverse the number
        while (num != 0) {
            int digit = num % 10;        // Get last digit
            rev = rev * 10 + digit;      // Build reversed number
            num = num / 10;              // Remove last digit
        }
        
        // Check palindrome condition
        if (originalNum == rev) {
            System.out.println(originalNum + " is a Palindrome.");
        } else {
            System.out.println(originalNum + " is NOT a Palindrome.");
        }
    }
}
