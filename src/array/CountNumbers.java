package array;

import java.util.Scanner;

public class CountNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size");
		int arraySiz = sc.nextInt();
		int[] arr = new int[arraySiz];
        int positive = 0, negative = 0, zero = 0;

        // Input numbers from user
        System.out.println("Enter the numbers:");
        for (int i = 0; i < arraySiz; i++) {
            arr[i] = sc.nextInt();
            
            if(arr[i]>0) {
            	positive++;
            }
            else if(arr[i]<0) {
            	negative++;
            }
            else {
            	zero++;
            }
        }
        

//        // Count positive, negative, and zero using math trick
//        for (int i = 0; i < arraySiz; i++) {
//            positive += (arr[i] > 0) ? 1 : 0;
//            negative += (arr[i] < 0) ? 1 : 0;
//            zero += (arr[i] == 0) ? 1 : 0;
//        }

        // Display counts
        System.out.println("Positive numbers count: " + positive);
        System.out.println("Negative numbers count: " + negative);
        System.out.println("Zero count: " + zero);
    }
}
