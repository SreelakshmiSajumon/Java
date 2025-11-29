package oopspkg;

abstract class Car{
	
	public void speedEngine() {
		System.out.println("Speed of Engine");
	}
	
	abstract public void acceleration();
	abstract public void mileage();
}

 class Kia extends Car {

	@Override
	public void acceleration() {
		System.out.println("Kia Acceleration");
		
	}

	@Override
	public void mileage() {
		System.out.println("Kia Mileage");
		
	}
	 
	
}
 
 class Lancer extends Car{

	@Override
	public void acceleration() {
		System.out.println("Lancer Acceleration");
		
	}

	@Override
	public void mileage() {
		System.out.println("Lancer Mileage");
		
	}
	 
 }

public class AbstractionPg {

	public static void main(String[] args) {
		Kia ob=new Kia();
		ob.acceleration();
		ob.mileage();
		ob.speedEngine();
		
		
		Lancer ob2=new Lancer();
		ob2.mileage();
		ob2.acceleration();
		ob2.speedEngine();
		

	}

}
