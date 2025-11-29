package array;

import java.util.Scanner;

public class ArrayPg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int arraySiz = sc.nextInt();
		
		int[] arr = new int[arraySiz];
//		arr[0] = 10;
//		arr[1] = 20;
//		arr[2] = 30;
//		arr[3] = 40;
		System.out.println("Enter the numbers:");
		
		for(int i=0; i<arraySiz; i++)
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Entered Numbers:");
		
		for(int i=0; i<arraySiz; i++)
		{
			System.out.println(arr[i]);
		}
		

	}

}
