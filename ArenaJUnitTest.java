/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: ArenaJUnitTest.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(200.0, 100.0);

        assertEquals(200.0, arena.getLength(), 0.001);
        assertEquals(100.0, arena.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");

        assertEquals("Red", arena.getColor());
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Stadium");

        assertEquals("Stadium", arena.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Arena Length: 100.0 Width: 50.0 Color: Blue";

        assertEquals(expected, arena.toString());
    }
}
