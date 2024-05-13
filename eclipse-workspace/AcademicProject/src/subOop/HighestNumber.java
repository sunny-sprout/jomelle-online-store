package subOop;

import java.util.Scanner;

public class HighestNumber {

	public static void main(String[] args) {
		
		Scanner s = new Scanner (System.in);
        System.out.println("Enter 3 numbers: ");
        int num1 = s.nextInt();
        int num2 = s.nextInt();
        int num3 = s.nextInt();
        
        if (num1 > num2 && num3)
            System.out.println("Highest number: " + num1);
            else  if (num2 > num1 && num3)
            System.out.println("Highest number: " + num2);
            else if (num3 > num1 && num2)
            System.out.println("Highest number: " + num3);

	}

}
