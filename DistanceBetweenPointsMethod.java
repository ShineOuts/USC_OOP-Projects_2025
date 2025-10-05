/*
============================================================================
FILE        : DistanceBetweenPointsMethod.java
AUTHOR      : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds the distance between x1, x2, y1, y2 with 
              user input using methods
COPYRIGHT   : 09/30/2025
REVISION HISTORY
Date:       By:     Description:
09/30/2025  MAS     Added methods
============================================================================
*/
package Methods;

import java.util.Scanner;

public class DistanceBetweenPointsMethod {
    
    // Method to get X coordinates
    public static int[] getXCoordinates() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter x1 and x2:");
        int x1 = scanner.nextInt();
        int x2 = scanner.nextInt();
        return new int[]{x1, x2};
    }
    
    // Method to get Y coordinates
    public static int[] getYCoordinates() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter y1 and y2:");
        int y1 = scanner.nextInt();
        int y2 = scanner.nextInt();
        return new int[]{y1, y2};
    }
    
    // Method to calculate distance between two points
    public static double calculateDistance(int x1, int x2, int y1, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    
    // Method to display the result
    public static void displayDistance(double distance) {
        System.out.println("The distance between the two points is: " + distance);
    }
    
    public static void main(String[] args) {
        // Get X coordinates
        int[] xCoords = getXCoordinates();
        int x1 = xCoords[0];
        int x2 = xCoords[1];
        
        // Get Y coordinates
        int[] yCoords = getYCoordinates();
        int y1 = yCoords[0];
        int y2 = yCoords[1];
        
        // Calculate distance
        double distance = calculateDistance(x1, x2, y1, y2);
        
        // Display result
        displayDistance(distance);
    }
}