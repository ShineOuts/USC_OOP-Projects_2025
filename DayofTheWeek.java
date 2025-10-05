/*
============================================================================
FILE : DayofTheWeek.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds the day of the week using Zeller's Congruence
COPYRIGHT : 09/23/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/
package ControlStructures;

import java.util.Scanner;

public class DayofTheWeek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter year: (e.g., 2012): ");
        int year = scanner.nextInt();

        System.out.print("Enter month: 1-12: ");
        int month = scanner.nextInt();

        System.out.print("Enter the day of the month: 1 - 31: ");
        int day = scanner.nextInt();

        if (month == 1) { month = 13; year--; }
        if (month == 2) { month = 14; year--; }

        int q = day;
        int m = month;
        int k = year % 100;
        int j = year / 100;

        int h = (q + (26 * (m + 1)) / 10 + k + k / 4 + j / 4 + 5 * j) % 7;

        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        System.out.println("Day of week is: " + days[h]);
    }
}
