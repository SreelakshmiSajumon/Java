package basicpackg;

public class OperatorsPg {

	public static void main(String[] args) {
	System.out.println("------Arithmetic Operators-------");
	int a=20;
	int b=10;
	
	System.out.println("a+b ="+(a+b));
	System.out.println("a-b ="+(a-b));
	System.out.println("a*b ="+(a*b));
	System.out.println("a/b ="+(a/b)); //Quotient
	System.out.println("a%b ="+(a%b)); //Remainder
	
	System.out.println("------Assignment Operators-------");
	int c=a;
	
	System.out.println("c=a"+c);
	System.out.println("a+=b"+(a+=b)); //a=a+b a=20+10=30
	System.out.println("a-=b"+(a-=b)); //a=a-b a=30-10=20
	
	System.out.println("------Relational Operators-------");
	int v1=20;
	int v2=30;
	
	System.out.println("v1==v2"+(v1==v2)); //false
	System.out.println("v1!=v2"+(v1!=v2)); //true
	System.out.println("v1>v2"+(v1>v2)); //false
	System.out.println("v1<v2"+(v1<v2)); //true
	System.out.println("v1>=v2"+(v1>=v2)); //false
	System.out.println("v1<=v2"+(v1<=v2)); //true
	
	System.out.println("------Logical Operators-------");
	String un="abc";
    String pwd="abc123";
    
    System.out.println((un=="abc") && (pwd=="abc123"));  // true
    System.out.println((un=="abcd") && (pwd=="abc123")); //false
    System.out.println((un=="abc") || (pwd=="abc1234")); //true
    System.out.println(!(un=="abc")); //false
   
    System.out.println("------Unary Operators-------");
 // ++ ---> increment by 1
 // -- ---> decrement by 1
    
    int u=27;
    System.out.println(u++); // u=27 post increment
    System.out.println(u); //u=28
    System.out.println(++u); //u=29 pre-increment
    System.out.println(u--); //u=29 post decrement
    System.out.println(u); //u=28
    System.out.println(--u); //u=27 pre-decrement
    
	}

}
