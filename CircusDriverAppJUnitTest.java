/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: CircusDriverAppJUnit.java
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

import java.util.List;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        List<Animal> animals = circus.getAnimals();

        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        circus.addAnimal(bird);

        List<Animal> animals = circus.getAnimals();

        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
        assertEquals(2, animals.get(0).getAge());
    }

    @Test
    void testDisplayAnimals() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        circus.addAnimal(dog);
        circus.addAnimal(bird);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));

            circus.displayAllAnimals();

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();

        assertTrue(result.contains("Shila"));
        assertTrue(result.contains("Tweety"));
    }

    @Test
    void testSortAnimalsByAge() {
        Dog dog = new Dog("Shila", 5, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        Horse horse = new Horse("Spirit", 8, "Mustang", "Black");

        circus.addAnimal(dog);
        circus.addAnimal(bird);
        circus.addAnimal(horse);

        circus.sortAnimalsByAge();

        List<Animal> animals = circus.getAnimals();

        assertEquals("Tweety", animals.get(0).getName());
        assertEquals("Shila", animals.get(1).getName());
        assertEquals("Spirit", animals.get(2).getName());
    }

    @Test
    void testSortAnimalsByName() {
        Dog dog = new Dog("Shila", 5, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        Horse horse = new Horse("Apollo", 8, "Mustang", "Black");

        circus.addAnimal(dog);
        circus.addAnimal(bird);
        circus.addAnimal(horse);

        circus.sortAnimalsByName();

        List<Animal> animals = circus.getAnimals();

        assertEquals("Apollo", animals.get(0).getName());
        assertEquals("Shila", animals.get(1).getName());
        assertEquals("Tweety", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));

            circus.searchAnimalByName("Shila");

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains(
            "Shila is in this circus."));
    }
}
