/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: Acrobatic.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClerkJUnitTest {

    @Test
    public void testConstructorAndInheritedGetters() {

        Clerk clerk = new Clerk(
            "Mike Bell", 30, 8, "Help Desk"
        );

        // Test inherited getters
        assertEquals("Mike Bell", clerk.getName());
        assertEquals(30, clerk.getAge());
        assertEquals(8, clerk.getYearsWorked());

        // Test clerk getter
        assertEquals("Help Desk", clerk.getJob());
    }

    @Test
    public void testToString() {

        Clerk clerk = new Clerk(
            "Alice Brown", 35, 12, "Secretary"
        );

        String expected =
            "Name: Alice Brown\n" +
            "Age: 35\n" +
            "Years Worked: 12\n" +
            "Job: Secretary";

        assertEquals(expected, clerk.toString());
    }

    @Test
    public void testDifferentclerkObjects() {

        Clerk clerk1 = new Clerk(
            "Mike Bell", 30, 8, "Help Desk"
        );

        Clerk clerk2 = new Clerk(
            "Alice Brown", 35, 12, "Secretary"
        );

        assertEquals("Mike Bell", clerk1.getName());
        assertEquals("Alice Brown", clerk2.getName());

        assertEquals("Help Desk", clerk1.getJob());
        assertEquals("Secretary", clerk2.getJob());
    }
}
