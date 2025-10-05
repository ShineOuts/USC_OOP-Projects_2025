/*
============================================================================
FILE        : ChocolateBarsMethods.java
AUTHOR      : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds your Basal Metabolic Rate and Calculates 
              the amount of Chocolate bars you need to maintain said 
              calorie count using methods
COPYRIGHT   : 09/30/2025
REVISION HISTORY
Date:       By:     Description:
09/30/2025  MAS     Added methods
============================================================================
*/
package Methods;

import java.util.Scanner;

public class ChocolateBarsMethods {
    
    // Method to get user weight
    public static int getWeight() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Weight in Pounds:");
        return scanner.nextInt();
    }
    
    // Method to get user height
    public static int getHeight() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Height in Inches:");
        return scanner.nextInt();
    }
    
    // Method to get user age
    public static int getAge() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Age in Years:");
        return scanner.nextInt();
    }
    
    // Method to calculate Female BMR
    public static double calculateFemaleBMR(int weight, int height, int age) {
        return 655 + (4.35 * weight) + (4.7 * height) - (4.7 * age);
    }
    
    // Method to calculate Male BMR
    public static double calculateMaleBMR(int weight, int height, int age) {
        return 66 + (6.23 * weight) + (12.7 * height) - (6.8 * age);
    }
    
    // Method to calculate chocolate bars needed
    public static double calculateChocolateBars(double bmr) {
        return bmr / 230;
    }
    
    // Method to display Female results
    public static void displayFemaleResults(double femaleBMR, double femaleChoco) {
        System.out.println("Your BMR (Female) is: " + femaleBMR + " calories per day");
        System.out.println("The amount of Chocolate you need is: " + femaleChoco);
    }
    
    // Method to display Male results
    public static void displayMaleResults(double maleBMR, double maleChoco) {
        System.out.println("Your BMR (Male) is: " + maleBMR + " calories per day");
        System.out.println("The amount of Chocolate you need is: " + maleChoco);
    }
    
    public static void main(String[] args) {
        // Get user input
        int weight = getWeight();
        int height = getHeight();
        int age = getAge();
        
        // Calculate BMR for both genders
        double femaleBMR = calculateFemaleBMR(weight, height, age);
        double maleBMR = calculateMaleBMR(weight, height, age);
        
        // Calculate chocolate bars needed
        double femaleChoco = calculateChocolateBars(femaleBMR);
        double maleChoco = calculateChocolateBars(maleBMR);
        
        // Display results
        displayFemaleResults(femaleBMR, femaleChoco);
        System.out.println(); // blank line
        displayMaleResults(maleBMR, maleChoco);
    }
}