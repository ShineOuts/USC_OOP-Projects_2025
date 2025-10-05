/*
============================================================================
FILE : DistanceBetweenTwoPoints.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds the distance between x1, x2, y1, y2 with user input 
COPYRIGHT : 09/17/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/
package BasicElementsofJava;

import java.util.Scanner;

public class DistanceBetweenTwoPoints {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asks the User For X1, X2, Y1, and Y2 locations
        System.out.println("Enter x1 and x2:");
        int x1 = scanner.nextInt();
        int x2 = scanner.nextInt();

        System.out.println("Enter y1 and y2:");
        int y1 = scanner.nextInt();
        int y2 = scanner.nextInt();

        //Calculates the distance
        double pointDistance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        //Displays the answer
        System.out.println("The distance between the two points is:" + pointDistance);

        scanner.close();
    }

}