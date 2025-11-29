package oopspkg;

class Shapes{
	public void area() {
		System.out.println("Area of different shapes:");
	}
}

class Rectangle extends Shapes{

	@Override
	public void area() {
		
		super.area();
		int l=10;
		int b=20;
		int area=l*b;
		System.out.println("Area of Rectangle=" +area);
		
		
	}
	
}

class Circle extends Shapes{

	@Override
	public void area() {
		super.area();
		int r=5;
		double area=3.14*r*r;
		System.out.println("Area of Circle=" +area);
	}
	
}

public class OverridingPg {

	public static void main(String[] args) {
		Rectangle ob1=new Rectangle();
		ob1.area();
		
		Circle ob2=new Circle();
		ob2.area();

	}

}
