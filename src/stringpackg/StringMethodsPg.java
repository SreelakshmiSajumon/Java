package stringpackg;

public class StringMethodsPg {

	public static void main(String[] args) {
		String s1="Java programming";
		String s2="Java";
		String s3="programming";
		String s4="java";
		
		//equals
		
		System.out.println(s1.equals(s2));
		System.out.println(s2.equals(s3));
		System.out.println(s2.equalsIgnoreCase(s4));
		
		//concat
		System.out.println(s2.concat(s3));
		System.out.println(3+4+s2+4+4);
		
		//contains
		System.out.println(s1.contains("Java"));
		
		//startWith and endsWith
		System.out.println(s1.startsWith("Java"));
		System.out.println(s1.endsWith("programming"));
		
		//toUpperCase and toLowerCase
		System.out.println(s2.toUpperCase());
		System.out.println(s2.toLowerCase());
		
		//charAt
		System.out.println(s2.charAt(1));
		
		//trim
		String s="     Hello World   ";
		System.out.println(s.trim());
		
		//length
		System.out.println(s1.length());
		
		//replace
		System.out.println(s2.replace("Java", "SQL"));
		
		//toCharArray
		String s5="Hello July";
		char[] arr=s5.toCharArray();
		for(char c : arr) {
			System.out.println(c);
		}
		
		//split
		String s6="New String Methods";
		String s7="apple, banana, grapes";
		String[] s6Array=s6.split(" ");
		for(String tmp:s6Array) {
			System.out.println(tmp);
		}
	}

}
