package binary_calculator_APP;

import java.util.Scanner;
import java.io.PrintStream;

public class b_c_app {
	//Creating Scanner for System.in
	static Scanner usin = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		//Creating Variables
		PrintStream so = System.out;
		String Bin1, Bin2;
		
		//Asking for user input
		so.println("Enter the first Binary Number: ");
		Bin1 = usin.nextLine();
		so.println("Enter the second Binary Number: ");
		Bin2 = usin.nextLine();
		
		//Outputting binary calculation
		so.println("The Summation: " + Integer.toBinaryString(Integer.parseInt(Bin1,2) + Integer.parseInt(Bin2,2)));
		so.println("The Difference: " + Integer.toBinaryString(Integer.parseInt(Bin1,2) - Integer.parseInt(Bin2,2)));
		so.println("The Multiple: " + Integer.toBinaryString(Integer.parseInt(Bin1,2) * Integer.parseInt(Bin2,2)));
		so.println("The Quotient: " + Integer.toBinaryString(Integer.parseInt(Bin1,2) / Integer.parseInt(Bin2, 2)));
	}
}
