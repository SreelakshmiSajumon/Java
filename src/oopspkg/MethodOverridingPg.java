package oopspkg;

class Phone1{
	
	public void call() {
		System.out.println("Calling");
	}
	
}

class SamsungG extends Phone1{

	@Override
	public void call() {
		System.out.println(" Samsung Calling");
		super.call();
	}
	
}

public class MethodOverridingPg {

	public static void main(String[] args) {
		SamsungG ob=new SamsungG();
		ob.call();

	}

}
