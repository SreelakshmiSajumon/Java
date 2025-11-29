package basicpackg;

public class Swap {

	public static void main(String[] args) {
		
		//first program
		int x=45;
		int y=23;
		
		System.out.println((x==y)); 
		
		// second program , swapping using temporary variable
		int a=20;
		int b=30;
		int temp;   
		
	    temp = a;   
	    a = b;      
	    b = temp;   
	        
	        System.out.println("After swapping: a = " + a + ", b = " + b);
	        
	        //third program, swapping without using temporary variable
		        int p = 20;
		        int q = 30;
	
		        System.out.println("Before swapping: p = " + p + ", q = " + q);
	
		        p = p + q;  
		        q = p - q;  
		        p = p - q; 
	
		        System.out.println("After swapping: p = " + p + ", q = " + q);

	}

}
