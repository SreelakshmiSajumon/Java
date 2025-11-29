package basicpackg;

public class Fruits {
	
	String fruitColour;
	int fruitPrice;

	public static void main(String[] args) {
		
		Fruits orange=new Fruits();
		Fruits apple=new Fruits();
		Fruits grapes=new Fruits();
		
		System.out.println(orange.fruitColour="Orange");
		System.out.println(orange.fruitPrice=180); 
		
		System.out.println(apple.fruitColour="Apple");
		System.out.println(apple.fruitPrice=100); 
		
		System.out.println(grapes.fruitColour="Grapes");
		System.out.println(grapes.fruitPrice=200); 

	}

}
