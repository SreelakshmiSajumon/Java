package oopspkg;

class Employee extends Member{
	String specialization;
}

class Manager extends Member{
	String dept;
}

public class Member {
	
	String name;
	int age;
	long phoneNumber;
	String address;
	int salary;
	
	public void printDetails() {
		System.out.println("Name of member:" +name);
		System.out.println("Age of member:" +age);
		System.out.println("Phone Number:" +phoneNumber);
		System.out.println("Location:" +address);
		System.out.println("Member Salary:" +salary);
		
	}

	public static void main(String[] args) {
		Employee ob1=new Employee();
		ob1.name="Ved";
		ob1.age=23;
		ob1.phoneNumber=545456786;
		ob1.address="Kochi";
		ob1.salary=50000;
		ob1.printDetails();
		System.out.println(ob1.specialization="Testing");
		
		Manager ob2=new Manager();
		ob2.name="Sree";
		ob2.age=24;
		ob2.phoneNumber=7686787;
		ob2.address="Kottayam";
		ob2.salary=876876;
		ob2.printDetails();
		System.out.println(ob2.dept="IT");

	}

}
