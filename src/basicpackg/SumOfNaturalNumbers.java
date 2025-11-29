package basicpackg;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        int sum = 0;

        // Loop from 1 to 10 and add each number
        for (int i = 1; i <= 10; i++) {
            sum = sum + i;   // or sum += i;
        }

        // Display the result
        System.out.println("The sum of the first 10 natural numbers is: " + sum);
    }
}

