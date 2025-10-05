/*
============================================================================
FILE        : MultiplytheDigitsMethod.java
AUTHOR      : Merkel Andre' D. Sepe
DESCRIPTION : Code that Gets the Initial digit of the Hundreths, Tenths, 
              and Ones Place and multiply them using methods
COPYRIGHT   : 09/30/2025
REVISION HISTORY
Date:       By:     Description:
09/30/2025  MAS     Added methods with getters/setters
============================================================================
*/
package Methods;

import java.util.Scanner;

public class MultiplytheDigitsMethod {
    
    // Instance variables
    private int hundreds;
    private int tens;
    private int ones;
    private int product;
    private int originalNumber;
    
    // Getters
    public int getHundreds() {
        return hundreds;
    }
    
    public int getTens() {
        return tens;
    }
    
    public int getOnes() {
        return ones;
    }
    
    public int getProduct() {
        return product;
    }
    
    public int getOriginalNumber() {
        return originalNumber;
    }
    
    // Setters
    public void setHundreds(int hundreds) {
        this.hundreds = hundreds;
    }
    
    public void setTens(int tens) {
        this.tens = tens;
    }
    
    public void setOnes(int ones) {
        this.ones = ones;
    }
    
    public void setProduct(int product) {
        this.product = product;
    }
    
    public void setOriginalNumber(int originalNumber) {
        this.originalNumber = originalNumber;
    }
    
    // Method to extract digits
    public void extractDigits(int number) {
        setOriginalNumber(number);
        
        setHundreds(number / 100);
        number %= 100;
        
        setTens(number / 10);
        number %= 10;
        
        setOnes(number);
    }
    
    // Method to calculate the product
    public void calculateProduct() {
        setProduct(getHundreds() * getTens() * getOnes());
    }
    
    // Method to display individual digits
    public void displayDigits() {
        System.out.println("Hundreds place: " + getHundreds());
        System.out.println("Tens place: " + getTens());
        System.out.println("Ones place: " + getOnes());
    }
    
    // Method to display the product
    public void displayProduct() {
        System.out.println("The Product of all Digits is: " + getProduct());
    }
    
    // Method to get user input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number between 0 and 1000:");
        int number = scanner.nextInt();
        scanner.close();
        return number;
    }
    
    public static void main(String[] args) {
        // Create an instance of the class
        MultiplytheDigitsMethod digitMultiplier = new MultiplytheDigitsMethod();
        
        // Get user input
        int number = getUserInput();
        
        // Extract the digits
        digitMultiplier.extractDigits(number);
        
        // Calculate the product
        digitMultiplier.calculateProduct();
        
        // Display the results
        digitMultiplier.displayDigits();
        digitMultiplier.displayProduct();
    }
}