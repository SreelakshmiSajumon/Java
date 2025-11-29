package stringpackg;

import java.util.Scanner;

public class AreaMethods {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AreaMethods ob = new AreaMethods();

        // 1. Without return type and without arguments
        ob.squareArea(); 

        // 2. With return type and with arguments
        double rectArea = ob.rectangleArea(10, 20);
        System.out.println("Area of Rectangle = " + rectArea);

        // 3. With return type and without arguments
        double triArea = ob.triangleArea();
        System.out.println("Area of Triangle = " + triArea);

        // 4. Without return type and with arguments
        ob.circleArea(7); 

    }

    // 1. Method without return type and without arguments
    public void squareArea() {
        int side = 5;
        int area = side * side;
        System.out.println("Area of Square = " + area);
    }

    // 2. Method with return type and with arguments
    public double rectangleArea(int l, int b) {
        return l * b;
    }

    // 3. Method with return type and without arguments
    public double triangleArea() {
        int b = 10, h = 8;
        double area = 0.5 * b * h;
        return area;
    }

    // 4. Method without return type and with arguments
    public void circleArea(double r) {
        double area = 3.14 * r * r;
        System.out.println("Area of Circle = " + area);
    }
}
