/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: DogJUnitTest.java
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

public class DogJUnitTest {

    private Dog dog;

    @BeforeEach
    void setUp() {
        dog = new Dog("Buddy", 5, "Labrador", "Brown");
    }

    @Test
    void testGetAge() {
        assertEquals(5, dog.getAge());
    }
    void testGetName() {
        assertEquals("Buddy", dog.getName());
    }
    

    @Test
    void testEqualsSameFields() {
        Dog anotherDog = new Dog("Buddy", 5, "Labrador", "Brown");
        assertEquals(dog, anotherDog);
    }

}
