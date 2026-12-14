/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: AcrobaticJUnitTest.java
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

public class AcrobaticJUnitTest {

    @Test
    public void testConstructorAndInheritedGetters() {

        Acrobatic acrobatic = new Acrobatic(
            "Mike Bell", 30, 8, "Trapeze Artist"
        );

        // Test inherited getters
        assertEquals("Mike Bell", acrobatic.getName());
        assertEquals(30, acrobatic.getAge());
        assertEquals(8, acrobatic.getYearsWorked());

        // Test Acrobatic getter
        assertEquals("Trapeze Artist", acrobatic.getJob());
    }

    @Test
    public void testToString() {

        Acrobatic acrobatic = new Acrobatic(
            "Alice Brown", 35, 12, "Fire Breather"
        );

        String expected =
            "Name: Alice Brown\n" +
            "Age: 35\n" +
            "Years Worked: 12\n" +
            "Job: Fire Breather";

        assertEquals(expected, acrobatic.toString());
    }

    @Test
    public void testDifferentAcrobaticObjects() {

        Acrobatic acrobatic1 = new Acrobatic(
            "Mike Bell", 30, 8, "Trapeze Artist"
        );

        Acrobatic acrobatic2 = new Acrobatic(
            "Alice Brown", 35, 12, "Fire Breather"
        );

        assertEquals("Mike Bell", acrobatic1.getName());
        assertEquals("Alice Brown", acrobatic2.getName());

        assertEquals("Trapeze Artist", acrobatic1.getJob());
        assertEquals("Fire Breather", acrobatic2.getJob());
    }
}
