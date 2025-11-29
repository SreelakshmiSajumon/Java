package learnjava;

import java.util.Scanner;

public class ArmStrongNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
				
		int temp=n;
		int r,sum=0;
		
		while(n>0) {
			r=n%10;
			sum=sum+(r*r*r);
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("Entered number is armstrong number");
		}else {
			System.out.println("Entered number is not armstrong number");
		}
		
	}

}
