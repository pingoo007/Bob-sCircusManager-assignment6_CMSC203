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
public class Acrobatic extends Person {
    private String job;
    
   
    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name,age,yearsWorked);
        this.job = job;
        
    }

    public String getJob() {
        return job;
    }

    
    @Override
    public String toString() {
        return String.format(
            "Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
            super.getName(),
            super.getAge(),
            super.getYearsWorked(),
            job
        );
    }  
  
}
