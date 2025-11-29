package basicpackg;

import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();          // Read string from user

        String originalStr = str;            // Store original
        String rev = "";                     // To store reversed string

        // Reverse the string using a loop
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        // Compare original and reversed
        if (originalStr.equals(rev)) {
            System.out.println(originalStr + " is a Palindrome.");
        } else {
            System.out.println(originalStr + " is NOT a Palindrome.");
        }
    }
}
