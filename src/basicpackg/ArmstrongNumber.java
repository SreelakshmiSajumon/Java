package basicpackg;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;     // store original number
        int r, sum = 0;

        // calculate sum of cubes of each digit
        while (n > 0) {
            r = n % 10;            // get last digit
            sum = sum + (r * r * r); // cube and add
            n = n / 10;            // remove last digit
        }

        // check Armstrong condition
        if (temp == sum) {
            System.out.println(temp + " is an Armstrong number");
        } else {
            System.out.println(temp + " is NOT an Armstrong number");
        }
    }
}
