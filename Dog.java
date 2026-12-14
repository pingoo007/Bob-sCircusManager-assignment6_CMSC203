/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: Dog.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;
import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	public void move() {
    	System.out.println(name+" has moved.");
    }
        //Student Code
	
    @Override
	public void makeSound() {
    	System.out.println("WOOF");

    }
        //Student Code

    @Override
	public String getName() {
    	return name;
    }
        
	
    @Override
	public int getAge() {
    	return age;
    }
        //Student Code

    
    @Override
    public Dog clone() {
        return new Dog(this.name, this.age, this.species, this.color);
    }
        //Student Code

    
	@Override
	public boolean equals(Object obj) {

	    // Check reference equality
	    if (this == obj) {
	        return true;
	    }

	    // Check null or different class
	    if (obj == null || getClass() != obj.getClass()) {
	        return false;
	    }

	    Dog d = (Dog) obj;

	    // Compare fields
	    return this.age == d.age &&
	    	       Objects.equals(this.name, d.name) &&
	    	       Objects.equals(this.species, d.species) &&
	    	       Objects.equals(this.color, d.color);
	}
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality
        

    @Override
	public String toString() {
    	return "Name: "+name+" Age: "+age+" Species: "+species+" Color: "+color;
    }
    
}    
