/*
============================================================================
FILE : DectoHex.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that converts Decimal line of code to Hexidecimal 
COPYRIGHT : 09/23/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/package ControlStructures;

import java.util.Scanner;

public class DectoHex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = scanner.nextInt();

        String hex = "";
        int n = num;
        while (n > 0) {
            int rem = n % 16;
            if (rem < 10)
                hex = rem + hex;
            else
                hex = (char)('A' + (rem - 10)) + hex;
            n /= 16;
        }

        System.out.println("Hexadecimal: " + hex);
    }
}
