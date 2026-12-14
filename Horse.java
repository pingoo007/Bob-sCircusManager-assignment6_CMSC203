/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: Horse.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;

//import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
   	public void move() {
       	System.out.println(name+" has galloped.");
       }
           //Student Code
   	
       @Override
   	public void makeSound() {
       	System.out.println("NEIGH");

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
       public boolean equals(Object obj) {

           if (this == obj) {
               return true;
           }

           if (obj == null || getClass() != obj.getClass()) {
               return false;
           }

           Horse d = (Horse) obj;

           return this.age == d.age &&
                  this.name.equals(d.name) &&
                  this.species.equals(d.species) &&
                  this.color.equals(d.color);
       }
    

    @Override
    public String toString() {
    	return "Name: "+name+" Age: "+age+" Species: "+species+" Color: "+color;
    }

 
}
