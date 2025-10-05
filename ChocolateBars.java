/*
============================================================================
FILE : ChocolateBars.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds your Basal Metabolic Rate and Calculates the amount of Chocolate bars you need to maintain said calorie count
COPYRIGHT : 09/17/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/
package BasicElementsofJava;

import java.util.Scanner;

public class ChocolateBars {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asks the User for their Weight, Height, and Age
        System.out.println("Enter Your Weight in Pounds:");
        int userWeight = scanner.nextInt();

        System.out.println("Enter Your Height in Inches:");
        int userHeight = scanner.nextInt();

        System.out.println("Enter Your Age in Years:");
        int userAge = scanner.nextInt();
        
        //Calculates the Basal Metabolic Rate of the User
        double femaleBMR = 655 + (4.35 * userWeight) + (4.7 * userHeight) - (4.7 * userAge);
        double maleBMR = 66 + (6.23 * userWeight) + (12.7 * userHeight) - (6.8 * userAge);
        
        //Calculates the Chocolates they need to eat
        double maleChoco = maleBMR/230;
        double femaleChoco = femaleBMR/230;


        // Display the BMR calculations and how many chocolates they need
        System.out.println("Your BMR (Female) is: " + femaleBMR + " calories per day");
        System.out.println("The amount of Chocolate you need is:" + femaleChoco);

        System.out.println("Your BMR (Male) is: " + maleBMR + " calories per day");
        System.out.println("The amount of Chocolate you need is:" + maleChoco);

        scanner.close();
    }
}