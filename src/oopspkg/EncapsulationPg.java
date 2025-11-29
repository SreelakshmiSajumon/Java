package oopspkg;

class Student1{
	private int stId;
	private String stName;
	public int getStId() {
		return stId;
	}
	public void setStId(int stId) {
		this.stId = stId;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
	
}

public class EncapsulationPg {

	public static void main(String[] args) {
		Student1 ob=new Student1();
		ob.setStId(101);
		System.out.println(ob.getStId());
		
		ob.setStName("sree");
		System.out.println(ob.getStName());

}
}
