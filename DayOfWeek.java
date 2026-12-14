/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: DayOfWeek.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;
//Each day has a specific discount rate associated with it.
//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {
    MONDAY(0.10), TUESDAY(0.10), WEDNESDAY(0.10),THURSDAY(0.10),FRIDAY(0.10),
    // Student Code
    SATURDAY(0.0),SUNDAY(0.0);

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
}

