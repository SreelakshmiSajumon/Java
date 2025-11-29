package basicpackg;

public class NestedIfPg {

	public static void main(String[] args) {
		 int age = 18;
	        int weight = 45;

	        if (age >= 18) { 
	            if (weight > 50) { 
	                System.out.println("You are eligible to donate blood.");
	            } else {
	                System.out.println("You are not able to donate blood (under weight).");
	            }
	        } else {
	            System.out.println("You are not able to donate blood (under age).");
	        }

	}

}
