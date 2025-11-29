package oopspkg;

class Parent{
	int a;
	
	public void parentMethod() {
		System.out.println("Parent Details");
	}
	
}

class Child extends Parent{
	int b;
	
	public void childMethod() {
		System.out.println("Child Details");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		Child ob=new Child();
		ob.childMethod();
		ob.parentMethod();

	}

}
