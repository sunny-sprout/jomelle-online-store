package javaFundamentals;

import java.util.Scanner;

public class WhileLoops {

public static void main(String[] args) {
    
	Scanner s = new Scanner (System.in);
	
	String [] names = {"Elijah", "Micah", "Alvarez", "Muaña", "Emma"};
	
	System.out.println("Name to search: ");
	String search = s.nextLine();
	
	int i=0;
	
	while (i<names.length){
		
		if (names[i].equalsIgnoreCase(search)) {
			
			System.out.println("We found " + names[i]);
			break;
		} else {System.out.println(names[i]);
		}
		i++;
	}
	}}

	