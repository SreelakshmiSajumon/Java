package basicpackg;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i, count = 0;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        // Check for negative numbers
        if (n < 0) {
            System.out.println("Negative numbers cannot be prime.");
        }
        // 0 and 1 are not prime
        else if (n == 0 || n == 1) {
            System.out.println(n + " is not a prime number.");
        } 
        else {
            // check how many numbers divide n
            i = 1;
            while (i <= n) {
                if (n % i == 0) {
                    count = count + 1;
                }
                i++;
            }

            // if divisible only by 1 and itself → prime
            if (count == 2) {
                System.out.println(n + " is a prime number.");
            } else {
                System.out.println(n + " is not a prime number.");
            }
        }
    }
}
