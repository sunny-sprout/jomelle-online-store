package subOop;

public class GreatestValue {

	public static void main(String[] args) {
		
		int numberOne = 10;
		int numberTwo = 23;
		int numberThree = 5;
		
		int greatestValue = (numberOne > numberTwo) ? ((numberOne > numberThree) ? numberOne : numberThree) : ((numberTwo > numberThree) ? numberTwo : numberThree);
		
		System.out.println("number 1 = " + numberOne);
        System.out.println("number 2 = " + numberTwo);
        System.out.println("number 3 = " + numberThree);
        
        System.out.println();
        System.out.println("The highest number is = " + greatestValue);

	}

}
