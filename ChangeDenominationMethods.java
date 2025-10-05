/*
============================================================================
FILE        : ChangeDenominationMethods.java
AUTHOR      : Merkel Andre' D. Sepe
DESCRIPTION : Code that sorts the amount of coins into Quarters, Dimes, 
              Nickels, and Pennies using methods
COPYRIGHT   : 09/30/2025
REVISION HISTORY
Date:       By:     Description:
09/30/2025  MAS     Added methods with getters/setters
============================================================================
*/

package Methods;

import java.util.Scanner;

public class ChangeDenominationMethods {
    
    // Instance variables
    private int quarters;
    private int dimes;
    private int nickels;
    private int pennies;
    private int totalCents;
    
    // Getters
    public int getQuarters() {
        return quarters;
    }
    
    public int getDimes() {
        return dimes;
    }
    
    public int getNickels() {
        return nickels;
    }
    
    public int getPennies() {
        return pennies;
    }
    
    public int getTotalCents() {
        return totalCents;
    }
    
    // Setters
    public void setQuarters(int quarters) {
        this.quarters = quarters;
    }
    
    public void setDimes(int dimes) {
        this.dimes = dimes;
    }
    
    public void setNickels(int nickels) {
        this.nickels = nickels;
    }
    
    public void setPennies(int pennies) {
        this.pennies = pennies;
    }
    
    public void setTotalCents(int totalCents) {
        this.totalCents = totalCents;
    }
    
    // Method to calculate the change breakdown
    public void calculateChange(int cents) {
        setTotalCents(cents);
        
        setQuarters(cents / 25);
        cents %= 25;
        
        setDimes(cents / 10);
        cents %= 10;
        
        setNickels(cents / 5);
        cents %= 5;
        
        setPennies(cents);
    }
    
    // Method to display the results
    public void displayChange() {
        System.out.println("\nYour Change is:");
        System.out.println(getQuarters() + " Quarters");
        System.out.println(getDimes() + " Dimes");
        System.out.println(getNickels() + " Nickels");
        System.out.println(getPennies() + " Pennies");
    }
    
    // Method to get user input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Amount of Change (from 1 - 99 cents):");
        int cents = scanner.nextInt();
        scanner.close();
        return cents;
    }
    
    public static void main(String[] args) {
        // Create an instance of the class
        ChangeDenominationMethods changer = new ChangeDenominationMethods();
        
        // Get user input
        int cents = getUserInput();
        
        // Calculate the change
        changer.calculateChange(cents);
        
        // Display the results
        changer.displayChange();
    }
}
