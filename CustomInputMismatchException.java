
/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: CustomInputMismatchException.java
 * Due: 12/13/2026
 * Platform/Compiler: Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: JONATHAN ALAPATT */
package assignment6;
import java.util.InputMismatchException;

// Custom exception class for input mismatches
// Student Code
public class CustomInputMismatchException extends InputMismatchException{
	
	
	private static final long serialVersionUID = 1L;

	public CustomInputMismatchException(String message) {
	    super(message);
	}
	
}
