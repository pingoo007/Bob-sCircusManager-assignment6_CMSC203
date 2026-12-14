/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: TicketingOfficeJUnitTest.java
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

class TicketingOfficeJUnitTest {

    private TicketingOffice ticketingOffice;

    @BeforeEach
    void setUp() {
        ticketingOffice = new TicketingOffice("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", ticketingOffice.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, ticketingOffice.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, ticketingOffice.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", ticketingOffice.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        ticketingOffice.setSize(200.0, 100.0);

        assertEquals(200.0, ticketingOffice.getLength(), 0.001);
        assertEquals(100.0, ticketingOffice.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        ticketingOffice.setColor("Red");

        assertEquals("Red", ticketingOffice.getColor());
    }

    @Test
    void testSetBuildingType() {
        ticketingOffice.setBuildingType("Stadium");

        assertEquals("Stadium", ticketingOffice.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Ticketing Office Length: 100.0 Width: 50.0 Color: Blue";

        assertEquals(expected, ticketingOffice.toString());
    }
}
