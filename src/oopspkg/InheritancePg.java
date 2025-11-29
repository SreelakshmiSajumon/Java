package oopspkg;

class Person{
	String name;
	int age;
}

class Student extends Person{
	int student_id;
	
	public void display_students() {
		System.out.println("Name of student:" +name);
		System.out.println("Age:" +age);
		System.out.println("Student id:" +student_id);
	}
}

public class InheritancePg {

	public static void main(String[] args) {
		Student ob=new Student();
		ob.name="Sree";
		ob.age=24;
		ob.student_id=124;
		ob.display_students();
		

	}

}
