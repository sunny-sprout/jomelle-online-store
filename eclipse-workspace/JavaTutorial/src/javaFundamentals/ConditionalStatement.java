package javaFundamentals;

import java.util.Scanner;

public class ConditionalStatement {

	public static void main(String[] args) {
	
		Scanner s = new Scanner (System.in);
		
		boolean hasRuler = true;
		boolean hasBallpen = true;
		
		if (hasRuler && hasBallpen) 
			System.out.println ("You can come in");
			else System.out.println("You should go home");
		
		
}}
