package proj1;

import java.util.Scanner;

class AcademicActivityMuana {
    public static void main(String[] args) {
        
        double side1;
        double side2;
        double side3;
        double side4;
        double perimeterTrapezoid;
        double perimeterTriangle;
        double perimeterParallelogram;
        double perimeterRectangle;
       
        Scanner s = new Scanner (System.in);
        
        System.out.print("side1: ");
        side1 = s.nextDouble();
        
        System.out.print("side2: ");
        side2 = s.nextDouble();
        
        System.out.print("side3: ");
        side3 = s.nextDouble();
        
        System.out.print("side4: ");
        side4 = s.nextDouble();
        
        perimeterTrapezoid = side1 + side2 + side3 + side4;
        perimeterTriangle = side1 + side2 + side3;
        perimeterParallelogram = 2 * (side1 + side2);
        perimeterRectangle = (side1*2 + side2*2);
       
        System.out.println();
        
        System.out.println("Parallelogram Perimeter: " + perimeterParallelogram);
        System.out.println("Rectangle Perimeter    : " + perimeterRectangle);
        System.out.println("Trapezoid Perimeter    : " + perimeterTrapezoid);
        System.out.println("Triangle Perimeter     : " + perimeterTriangle);
        
    }
}

