package five;
public class Shape {
}

class Circle extends Shape {
	 void calculateArea(double radius) {
	        double area = 3.14 * radius * radius;
	        System.out.println("Area of Circle = " + area);
	    }
}
class Rectangle extends Shape {
    void calculateArea(double length, double width) {
        double area = length * width;
        System.out.println("Area of Rectangle = " + area);
    }
}