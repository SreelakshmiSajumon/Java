package basicpackg;

public class FirstProgram {

	public static void main(String[] args) {
		
		System.out.println("Sreelakshmi");
		System.out.print("Software Testing");
		System.out.println(" Kottayam");
		
		FirstProgram ob = new FirstProgram();
		ob.add();
		ob.multiplication();
		ob.division();
		ob.subtraction();
	}


  public void add() {
	  int a=10, b=25;
	  int c;
	  c= a+b;
	  System.out.println(c);
	  
  }
  
  public void multiplication() {
	  int a=10, b=5;
	  int c;
	  c= a*b;
	  System.out.println(c);
	  
  }
  
  public void division() {
	  int a=10, b=5;
	  int c;
	  c= a/b;
	  System.out.println(c);
	  
  }
  
  public void subtraction() {
	  int a=10, b=5;
	  int c;
	  c= a-b;
	  System.out.println(c);
	  
  }
}