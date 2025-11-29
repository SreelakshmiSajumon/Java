package array;

import java.util.Scanner;

public class ArrayString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int arraySiz = sc.nextInt();
		sc.nextLine(); // ✅ consume the leftover newline
		
		String[] arr = new String[arraySiz];

		System.out.println("Enter the names:");
		
		for(int i=0; i<arraySiz; i++)
		{
			arr[i]=sc.nextLine();
		}
		
		System.out.println("Entered Names:");
		
		for (String name : arr) {
            System.out.println(name);
        }
//		for(int i=0; i<arraySiz; i++)
//		{
//			System.out.println(arr[i]);
//		}
		

	}

}
