package oopspkg;

public class MethodOverLoadingPg {

    // Method 1 - No parameters
    public void add() {
        int a = 10, b = 20;
        int c = a + b;
        System.out.println("Sum (no args): " + c);
    }

    // Method 2 - Two int parameters
    public void add(int a, int b) {
        int c = a + b;
        System.out.println("Sum (int, int): " + c);
    }

    // Method 3 - double and int parameters
    public void add(double a, int b) {
        double c = a + b;
        System.out.println("Sum (double, int): " + c);
    }

    // Main method
    public static void main(String[] args) {
        MethodOverLoadingPg ob = new MethodOverLoadingPg();

        ob.add();             // calls method 1
        ob.add(10, 20);       // calls method 2
        ob.add(4.5, 10);      // calls method 3
    }
}
