/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: Circus.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */

package assignment6;
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add animal
    public void addAnimal(Animal a) {
    	animals.add(a);
    }


    // Display all animals
    public void displayAllAnimals() {
    	for(Animal a : animals ) {
    		System.out.println(a.toString());   
    		}
    }

    //adds a person
    public void addPerson(Person p) {
    	persons.add(p);
    }

    //display all persons
    public void displayAllPersons() {
    	for(Person p : persons ) {
    		System.out.println(p.toString());   
    		}
    }
  

    //adds a building
    public void addBuilding(Building b) {
    	buildings.add(b);
    }
    //display building
    public void displayAllBuildings() {
    	for(Building b : buildings ) {
    		System.out.println(b.toString());   
    		}
    }


    // Selection sort to sort animals by age
    // Student Code
    public void sortAnimalsByAge() {

        for (int i = 0; i < animals.size() - 1; i++) {

            int smallest = Integer.MAX_VALUE;
            int smallestIndex = i;

            // Find the smallest age in the unsorted portion
            for (int j = i; j < animals.size(); j++) {

                if (animals.get(j).getAge() < smallest) {
                    smallest = animals.get(j).getAge();
                    smallestIndex = j;
                }
            }

            // Swap the two Animal objects
            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallestIndex));
            animals.set(smallestIndex, temp);
        }
    }
    

    // Selection sort to sort animals by name
    // Student Code
    public void sortAnimalsByName() {

        for (int i = 0; i < animals.size() - 1; i++) {

            int smallestIndex = i;

            // Find alphabetically smallest name
            for (int j = i + 1; j < animals.size(); j++) {

                if (animals.get(j).getName().compareToIgnoreCase(
                        animals.get(smallestIndex).getName()) < 0) {

                    smallestIndex = j;
                }
            }

            // Swap Animal objects
            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallestIndex));
            animals.set(smallestIndex, temp);
        }
    }
    

    // Search for an animal by name
    // Student Code
    public void searchAnimalByName(String name) {
        boolean found = false;

        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println(a.getName() +
                    " is in this circus.");
                found = true;
            }
        }

        if (!found) {
            System.out.println(name +
                " is not in this circus.");
        }
    }
    public List<Animal> getAnimals() {
        return animals;
    }
    

}
