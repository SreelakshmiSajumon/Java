package learnjava;

import java.util.Scanner;

public class AverageOfNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int number;
		int sum=0;
		
		System.out.println("Enter 10 digits");
		for(int i=1;i<=10;i++) {
			System.out.println("Enter number:" +i);
			number=sc.nextInt();
			sum=sum+number;
		}
		double avg=sum/10.0;
		System.out.println("Average of 10 digits is:" +avg);
	}

}
