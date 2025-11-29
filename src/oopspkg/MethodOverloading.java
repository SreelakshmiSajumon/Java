package oopspkg;

public class MethodOverloading {
	
	public void add() {
		
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
		
	}
	
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	
	public  void add(double a, int b) {
		double c=a+b;
		System.out.println(c);
	}
	
	public  void add(int a, int b, int c) {
		double d=a+b+c;
		System.out.println(d);
	}

	public static void main(String[] args) {
		MethodOverloading ob=new MethodOverloading();
		ob.add();
		ob.add(10, 20);
		ob.add(4.5, 5);
		ob.add(10, 10, 10);

	}
	
	

}
