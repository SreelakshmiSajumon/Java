package stringpackg;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   
        System.out.print("Enter a string: ");
        String input = sc.nextLine();          //CAR 012

        String reversed = "";  // Empty string to store reversed result

        // Loop from last character to first
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i); // Add each character
        }

        System.out.println("Reversed String: " + reversed);

    }
}
