package subOop;

import java.util.Scanner;

public class Average {

	public static void main(String[] args) {
		
		try (Scanner ave = new Scanner(System.in)) {
			System.out.print("Number 1 = ");
			int numberOne = ave.nextInt();
			
			System.out.println();
			
			System.out.print("Number 2 = ");
			int numberTwo = ave.nextInt();
			
			System.out.println();

			System.out.print("Number 3 = ");
			int numberThree = ave.nextInt();
				
			int average = (numberOne + numberTwo + numberThree)/3;
			
			System.out.println();
			
			System.out.println("Average is = " + average);
		}

	}

}
