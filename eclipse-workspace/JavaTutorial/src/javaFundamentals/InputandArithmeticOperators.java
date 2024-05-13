package javaFundamentals;

import java.util.Scanner;

public class InputandArithmeticOperators {

	public static void main(String[] args) {

		float num1;
		float num2;
		float result;
		
		Scanner s = new Scanner (System.in);
		
		System.out.print("num1: ");
		num1 = s.nextFloat();
		
		System.out.print("num2: ");
		num2 = s.nextFloat();
		
		result = num1 - num2;
		
		System.out.println("Result: " + num1 + "-" + num2 + " = " + result );
	
	}

}
