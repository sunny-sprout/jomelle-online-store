package proj1;

import java.util.Scanner;

//Define a Shape interface with a method for calculating perimeter.
interface Shape {
double calculatePerimeter();
}

//Rectangle class implementing the Shape interface.
class Rectangle implements Shape {
private double length;
private double width;

public Rectangle(double length, double width) {
   this.length = length;
   this.width = width;
}

@Override
public double calculatePerimeter() {
   return 2 * (length + width);
}
}

//Parallelogram class implementing the Shape interface.
class Parallelogram implements Shape {
private double base;
private double side;

public Parallelogram(double base, double side) {
   this.base = base;
   this.side = side;
}

@Override
public double calculatePerimeter() {
   return 2 * (base + side);
}
}

//Triangle class implementing the Shape interface.
class Triangle implements Shape {
private double side1;
private double side2;
private double side3;

public Triangle(double side1, double side2, double side3) {
   this.side1 = side1;
   this.side2 = side2;
   this.side3 = side3;
}

@Override
public double calculatePerimeter() {
   return side1 + side2 + side3;
}
}

//Trapezoid class implementing the Shape interface.
class Trapezoid implements Shape {
private double base1;
private double base2;
private double side1;
private double side2;

public Trapezoid(double base1, double base2, double side1, double side2) {
   this.base1 = base1;
   this.base2 = base2;
   this.side1 = side1;
   this.side2 = side2;
}

@Override
public double calculatePerimeter() {
   return base1 + base2 + side1 + side2;
}
}

public class ActivityAcademic {

	public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     // Input for Rectangle
     System.out.print("Enter length of Rectangle: ");
     double length = scanner.nextDouble();
     System.out.print("Enter width of Rectangle : ");
     double width = scanner.nextDouble();
     Rectangle rectangle = new Rectangle(length, width);

     // Space in between
     System.out.println();
     
     // Calculate and display perimeters
     System.out.println("Perimeter of Rectangle    : " + rectangle.calculatePerimeter());
    
     // Space in between
     System.out.println();
     
     // Input for Parallelogram
     System.out.print("Enter base of Parallelogram: ");
     double base = scanner.nextDouble();
     System.out.print("Enter side of Parallelogram: ");
     double side = scanner.nextDouble();
     Parallelogram parallelogram = new Parallelogram(base, side);
     
     // Space in between
     System.out.println();
     
     // Calculate and display perimeters
     System.out.println("Perimeter of Parallelogram: " + parallelogram.calculatePerimeter());
     
     // Space in between
     System.out.println();
     
     // Input for Triangle
     System.out.print("Enter side 1 of Triangle: ");
     double side1 = scanner.nextDouble();
     System.out.print("Enter side 2 of Triangle: ");
     double side2 = scanner.nextDouble();
     System.out.print("Enter side 3 of Triangle: ");
     double side3 = scanner.nextDouble();
     Triangle triangle = new Triangle(side1, side2, side3);
     
     // Space in between
     System.out.println();
     
     // Calculate and display perimeters
     System.out.println("Perimeter of Triangle     : " + triangle.calculatePerimeter());
     
     // Space in between
     System.out.println();
     
     // Input for Trapezoid
     System.out.print("Enter base1 of Trapezoid: ");
     double base1 = scanner.nextDouble();
     System.out.print("Enter base2 of Trapezoid: ");
     double base2 = scanner.nextDouble();
     System.out.print("Enter side1 of Trapezoid: ");
     double sideT1 = scanner.nextDouble();
     System.out.print("Enter side2 of Trapezoid: ");
     double sideT2 = scanner.nextDouble();
     Trapezoid trapezoid = new Trapezoid(base1, base2, sideT1, sideT2);

     // Space in between
     System.out.println();
     
     // Calculate and display perimeters
     System.out.println("Perimeter of Trapezoid    : " + trapezoid.calculatePerimeter());

     scanner.close();
 }
}
