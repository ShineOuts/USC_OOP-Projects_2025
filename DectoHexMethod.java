/*
============================================================================
FILE : DectoHexMethod.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that converts Decimal line of code to Hexadecimal 
COPYRIGHT : 09/30/2025
REVISION HISTORY
============================================================================
*/
package Methods;

import java.util.Scanner;

public class DectoHexMethod {
    private int decimalNumber;   // field
    private String hexNumber;    // field

    // Setter
    public void setDecimalNumber(int decimalNumber) {
        this.decimalNumber = decimalNumber;
        this.hexNumber = convertToHex(decimalNumber);
    }

    // Getter for decimal
    public int getDecimalNumber() {
        return decimalNumber;
    }

    // Getter for hexadecimal
    public String getHexNumber() {
        return hexNumber;
    }

    // Method to convert decimal to hex
    private String convertToHex(int num) {
        if (num == 0) return "0"; // handle case for 0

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
        return hex;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DectoHexMethod converter = new DectoHexMethod();

        System.out.print("Enter a decimal number: ");
        int num = scanner.nextInt();

        converter.setDecimalNumber(num);

        System.out.println("Decimal: " + converter.getDecimalNumber());
        System.out.println("Hexadecimal: " + converter.getHexNumber());

        scanner.close();
    }
}
