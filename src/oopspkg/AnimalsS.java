package oopspkg;

interface Animal{
	public void eat();
	public void sleep();
}

class Monkey{
	public void jump() {
		System.out.println("Monkey Jump");
	}
	
	public void bite() {
		System.out.println("Monkey Bite");
		
	}
}

class Human extends Monkey implements Animal{
	public void speak() {
		System.out.println("Human speaks");
	}

	@Override
	public void eat() {
		System.out.println("Human eats");
		
	}

	@Override
	public void sleep() {
		System.out.println("Human sleeps");
		
	}
	
}
	
public class AnimalsS {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.jump();
		ob.bite();
		
		ob.speak();
		ob.eat();
		ob.sleep();

	}

}
