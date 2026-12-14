/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: BirdJUnitTest.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */


package assignment6;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BirdJUnitTest {

    private Bird bird;

    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
    }

    @Test
    void testGetName() {
        assertEquals("Tweety", bird.getName());
    }


    @Test
    void testEqualsWithSameAttributes() {
        Bird sameBird = new Bird("Tweety", 2, "Canary", "Yellow");
        assertEquals(bird, sameBird);
    }

    @Test
    void testNotEqualsWithDifferentName() {
        Bird different = new Bird("Polly", 2, "Canary", "Yellow");
        assertNotEquals(bird, different);
    }

}
