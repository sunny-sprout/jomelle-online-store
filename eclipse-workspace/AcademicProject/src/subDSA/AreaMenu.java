package subDSA;

import java.util.Scanner;

public class AreaMenu {

		public static void main(String[] args) {

			   Scanner menu = new Scanner(System.in);

			   System.out.println("Select a shape to calculate its area:");
			   System.out.println("C. Circle");
			   System.out.println("R. Rectangle");
			   System.out.println("S. Square");
			   System.out.println("T. Triangle");

			   char choice = menu.next().charAt(0);    
			   double area = 0.0;

			   
			   switch (choice) {
			         case 'C': // Circle
			        	 System.out.print("Enter the radius of the circle: ");
			             double radius = menu.nextDouble();
			             area = calculateCircleArea(radius);
			             break;

			         case 'R': // Rectangle
			             System.out.print("Enter the length of the rectangle: ");
			             double length = menu.nextDouble();
			             System.out.print("Enter the width of the rectangle: ");
			             double width = menu.nextDouble();
			             area = calculateRectangleArea(length, width);
			             break;

			         case 'S': // Square
			              System.out.print("Enter the side length of the square: ");
			              double sideLength = menu.nextDouble();
			              area = calculateSquareArea(sideLength);
			              break;

			         case 'T': // Triangle
			              System.out.print("Enter the base length of the triangle: ");
			              double base = menu.nextDouble();
			              System.out.print("Enter the height of the triangle: ");
			              double height = menu.nextDouble();
			              area = calculateTriangleArea(base, height);
			              break;

			          default:
			              System.out.println("Invalid choice.");
			              System.exit(0);
			        }

			        System.out.println("The area is: " + area);
			    }

			    // Area calculation methods for different shapes
			    public static double calculateCircleArea(double radius) {
			        return Math.PI * radius * radius;
			    }

			    public static double calculateRectangleArea(double length, double width) {
			        return length * width;
			    }

			    public static double calculateSquareArea(double sideLength) {
			        return sideLength * sideLength;
			    }

			    public static double calculateTriangleArea(double base, double height) {
			        return 0.5 * base * height;
			    }

		}


