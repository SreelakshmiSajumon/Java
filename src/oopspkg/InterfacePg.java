package oopspkg;

interface Bike{
	public void bikeSpeed();
	public void bikeAccelerartion();
	
}

interface MotorBike extends Bike{
	
}

class Splendor implements Bike, MotorBike{

	@Override
	public void bikeSpeed() {
		System.out.println("Splendor Speed");
		
	}

	@Override
	public void bikeAccelerartion() {
		System.out.println("Splendor Acceleration");
		
	}
	
}
public class InterfacePg {

	public static void main(String[] args) {
		MotorBike ob=new Splendor();
		ob.bikeSpeed();
		ob.bikeAccelerartion();

	}

}
