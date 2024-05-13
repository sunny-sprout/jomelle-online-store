package subOop;

	import java.io.BufferedReader;
	import java.io.IOException;
	import java.io.InputStreamReader;

	public class LastThreeWords {
	    public static void main(String[] args) {
	        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

	        try {
	            System.out.print("Enter word One  : ");
	            String wordOne = reader.readLine();

	            System.out.print("Enter word Two  : ");
	            String wordTwo = reader.readLine();

	            System.out.print("Enter word Three: ");
	            String wordThree = reader.readLine();
	            
	            System.out.println();

	            System.out.println(wordOne + " " + wordTwo + " " + wordThree);

	            // Close the BufferedReader
	            reader.close();
	        } catch (IOException e) {
	            System.err.println("Error reading input: " + e.getMessage());
	        }
	    }
	}

