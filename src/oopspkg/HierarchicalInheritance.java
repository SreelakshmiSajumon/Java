package oopspkg;

class Phone{
	public void callMethod() {
		System.out.println("Call");
	}
}

class Samsung extends Phone{
	public void samsungMethod(){
		System.out.println("Samsung features");
	}
}

class Iphone extends Phone{
	public void iphoneMethod() {
		System.out.println("Iphone features");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		Samsung ob=new Samsung();
		ob.samsungMethod();
		ob.callMethod();
		
		Iphone ob2=new Iphone();
		ob2.iphoneMethod();
		ob2.callMethod();
		

	}

}
