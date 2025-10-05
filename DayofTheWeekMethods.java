/*
============================================================================
FILE : DayofTheWeekMethods.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that finds the day of the week using Zeller's Congruence
COPYRIGHT : 09/30/2025
REVISION HISTORY
Date:        By:                Description:
09/30/2025   M.A.D. Sepe        Refactored into methods with getter/setter

============================================================================
*/
package Methods;

import java.util.Scanner;

public class DayofTheWeekMethods {
    private int year;       // field for year
    private int month;      // field for month
    private int day;        // field for day
    private String dayName; // computed day of the week

    // Setter
    public void setDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
        this.dayName = calculateDay(year, month, day);
    }

    // Getter for year
    public int getYear() {
        return year;
    }

    // Getter for month
    public int getMonth() {
        return month;
    }

    // Getter for day
    public int getDay() {
        return day;
    }

    // Getter for day name
    public String getDayName() {
        return dayName;
    }

    // Method to calculate day using Zeller's Congruence
    private String calculateDay(int year, int month, int day) {
        if (month == 1) { month = 13; year--; }
        if (month == 2) { month = 14; year--; }

        int q = day;
        int m = month;
        int k = year % 100;
        int j = year / 100;

        int h = (q + (26 * (m + 1)) / 10 + k + k / 4 + j / 4 + 5 * j) % 7;

        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        return days[h];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DayofTheWeekMethods finder = new DayofTheWeekMethods();

        System.out.print("Enter year (e.g., 2012): ");
        int year = scanner.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Enter day of the month (1-31): ");
        int day = scanner.nextInt();

        finder.setDate(year, month, day);

        System.out.println("Date entered: " + finder.getMonth() + "/" + finder.getDay() + "/" + finder.getYear());
        System.out.println("Day of the week is: " + finder.getDayName());

        scanner.close();
    }
}
