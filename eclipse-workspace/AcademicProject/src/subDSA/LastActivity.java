package subDSA;

import java.util.Scanner;

public class LastActivity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Area Menu:");
            System.out.println("C. Circle");
            System.out.println("R. Rectangle");
            System.out.println("S. Square");
            System.out.println("T. Triangle");
            System.out.print("Select an option: ");

            String selection = scanner.nextLine().toUpperCase();

            switch (selection) {
                case "C":
                    System.out.print("Enter the radius (r): ");
                    double radius = scanner.nextDouble();
                    scanner.nextLine(); 
                    
                    double circleArea = Math.PI * Math.pow(radius, 2);
                    System.out.println("The area of the circle is: " + circleArea);
                    break;

                case "R":
                    System.out.print("Enter the length (l): ");
                    double length = scanner.nextDouble();
                    System.out.print("Enter the width (w): ");
                    double width = scanner.nextDouble();
                    scanner.nextLine(); 
                    
                    double rectangleArea = length * width;
                    System.out.println("The area of the rectangle is: " + rectangleArea);
                    break;

                case "S":
                    System.out.print("Enter the side length (s): ");
                    double side = scanner.nextDouble();
                    scanner.nextLine(); 
                    
                    double squareArea = Math.pow(side, 2);
                    System.out.println("The area of the square is: " + squareArea);
                    break;

                case "T":
                    System.out.print("Enter the base (b): ");
                    double base = scanner.nextDouble();
                    System.out.print("Enter the height (h): ");
                    double height = scanner.nextDouble();
                    scanner.nextLine(); 
                    
                    double triangleArea = 0.5 * base * height;
                    System.out.println("The area of the triangle is: " + triangleArea);
                    break;

                default:
                    System.out.println("INVALID");
            }
        }
    }
}