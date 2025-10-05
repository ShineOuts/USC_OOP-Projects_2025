/*
============================================================================
FILE : MultiplytheDigits.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that Gets the Initial digit of the Hundreths, Tenths, and Ones Place and multiply them 
COPYRIGHT : 09/17/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/
package BasicElementsofJava;

import java.util.Scanner;

public class MultiplytheDigits {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		//Asks the User for amount of change
        System.out.println("Enter a Number between 0 and 1000:");
        int primaryNumber = scanner.nextInt();
        
        //Dumbway to get the number
        int Hundreths = primaryNumber / 100;
        primaryNumber %= 100;
        
        int Tenths = primaryNumber / 10;
        primaryNumber %= 10;
        
        int Ones = primaryNumber;
        
        //Multiplication of Numbers
        int Solution = Hundreths*Tenths*Ones;
        
        //Display All
        System.out.println(Hundreths);
        System.out.println(Tenths);
        System.out.println(Ones);
        System.out.println("The Product of all Digits is:" + Solution );
	scanner.close();
}
}

