/*
============================================================================
FILE : ChangeDenomination.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that sorts the amount of coins into Quarters, Dimes, Nickels, and Pennies, 
COPYRIGHT : 09/17/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/

package BasicElementsofJava;

import java.util.Scanner;

public class ChangeDenomination {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Asks the User for amount of change
        System.out.println("Enter Amount of Change (from 1 - 99 cents):");
        int cents = scanner.nextInt();

        // Calculate the amount
        int quarters = cents / 25;
        cents %= 25;

        int dimes = cents / 10;
        cents %= 10;

        int nickels = cents / 5;
        cents %= 5;

        int pennies = cents;

        // Output the result
        System.out.println("\nYour Change is:");
        System.out.println(quarters + " Quarters");
        System.out.println(dimes + " Dimes");
        System.out.println(nickels + " Nickels");
        System.out.println(pennies + " Pennies");

        scanner.close();
    }
}