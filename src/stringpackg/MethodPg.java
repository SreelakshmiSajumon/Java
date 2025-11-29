package stringpackg;

public class MethodPg {

	public static void main(String[] args) {
		MethodPg ob = new MethodPg();
		ob.add();
		int subans=ob.sub(50, 20);
		System.out.println(subans);
		//int mul_answr=ob.mul();
		System.out.println(ob.mul());
		ob.div(10, 5);

	}
	
	//Method without return type and without arguments
	public void add() {
		int a=5, b=10;
		int c=a+b;
		System.out.println(c);
	}
	
	//Method with return type and with arguments
	public int sub(int a,int b) {
		int c=a-b;
		return c;
	}
	
	//Method with return type and without arguments
	public int mul() {
		int a=2, b=5;
		int c=a*b;
		return c;
	}
	
	//Method without return type and with arguments
	public void div(double a, double b) {
		double c=a/b;
		System.out.println(c);
	}

}
