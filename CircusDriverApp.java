/*
 * Class: CMSC 203
 * Instructor: Professor Monshi
 * Description: CircusDriverApp.java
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
import java.util.Scanner;

public class CircusDriverApp {
	public static void main(String[] args) {
		Circus circus = new Circus();
		Scanner scanner = new Scanner(System.in);
		boolean exit = false;

		System.out.println("Welcome to Bob's Circus Management System!");

		while (!exit) {
			try {
				// Display menu
				System.out.println("\nMenu:");
				System.out.println("1. Add Animal");
				System.out.println("2. Add Person");
				System.out.println("3. Add Building");
				System.out.println("4. Generate Ticket");
				System.out.println("5. Display All Animals");
				System.out.println("6. Display All Persons");
				System.out.println("7. Display All Buildings");
				System.out.println("8. Sort Animals by Age");
				System.out.println("9. Sort Animals by Name");
				System.out.println("10. Search Animal by Name");
				System.out.println("11. Exit\n");

				System.out.print("Choose an option: ");

				// Use validateInput method
				int choice = 0;
				boolean validInput = false;

				// Retry until valid input is received
				while (!validInput) {
					try {
						choice = validateInput(scanner);
						scanner.nextLine(); 
						validInput = true;

					} catch (CustomInputMismatchException e) {
						// Student Code to print error message
						System.out.println("Error: Please input a number from 1 to 11.");

					}
				}

				switch (choice) {
				case 1:
					handleAddAnimal(circus, scanner);
					break;
				case 2:
					handleAddPerson(circus, scanner);
					break;
				case 3:
					handleAddBuilding(circus, scanner);
					break;
				case 4:
					handleGenerateTicket(scanner);
					break;
				case 5:
					System.out.println("Displaying all animals:");
					System.out.println("---------------------------");
					circus.displayAllAnimals();
					break;
				case 6:
					System.out.println("Displaying all persons:");
					System.out.println("---------------------------");
					circus.displayAllPersons();
					break;
				case 7:
					System.out.println("Displaying all buildings:");
					System.out.println("---------------------------");
					circus.displayAllBuildings();
					break;
				case 8:
					System.out.println("Sorting animals by age...");
					circus.sortAnimalsByAge();
					System.out.println("Animals sorted by age.");
					break;
				case 9:
					System.out.println("Sorting animals by name...");
					circus.sortAnimalsByName();
					System.out.println("Animals sorted by name.");
					break;
				case 10:
					System.out.print("Enter animal name to search: ");
					String name = scanner.nextLine();
					circus.searchAnimalByName(name);
					break;
				case 11:
					exit = true;
					System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
					break;
				default:
					System.out.println("Invalid option. Please choose again.");
				}

			} catch (Exception e) {
				System.out.println("An unexpected error occurred: " + e.getMessage());
				e.printStackTrace();
			}

		}

		scanner.close();
	}

	private static int validateInput(Scanner scanner)
	        throws CustomInputMismatchException {
	    try {
	        int input = scanner.nextInt();

	        if (input < 1 || input > 11) {
	            throw new CustomInputMismatchException(
	                "Please enter an integer from 1 to 11.");
	        }

	        return input;

	    } catch (InputMismatchException e) {
	        scanner.nextLine();

	        throw new CustomInputMismatchException(
	            "Please enter an integer from 1 to 11.");
	    }
	}
	private static int readInt(Scanner scanner, String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        String input = scanner.nextLine();

	        try {
	            return Integer.parseInt(input.trim());
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a whole number.");
	        }
	    }
	}

	private static double readDouble(Scanner scanner, String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        String input = scanner.nextLine();

	        try {
	            return Double.parseDouble(input.trim());
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a number.");
	        }
	    }
	}

	private static void handleAddAnimal(Circus circus, Scanner scanner) {

		System.out.println("Choose an animal type:");
		
		System.out.println("1. Dog");
		System.out.println("2. Lion");
		System.out.println("3. Bird");
		System.out.println("4. Horse");
		
		int type = readInt(scanner, "Enter animal type (1-4): ");
		

		System.out.println("Enter animal name: ");
		String name = scanner.nextLine();

		int age = readInt(scanner, "Enter animal age: ");

		System.out.println("Enter animal species: ");
		String species = scanner.nextLine();

		System.out.println("Enter animal color: ");
		String color = scanner.nextLine();

		Animal animal = null;

		switch (type) {

		case 1:
			animal = new Dog(name, age, species, color);
			break;

		case 2:
			animal = new Lion(name, age, species, color);
			break;

		case 3:
			animal = new Bird(name, age, species, color);
			break;

		case 4:
			animal = new Horse(name, age, species, color);
			break;

		default:
			System.out.println("Invalid animal type. Please try again.");
			return;
		}

		circus.addAnimal(animal);

		System.out.println("Animal added successfully!");
	}

	private static void handleAddPerson(Circus circus, Scanner scanner) {

		System.out.println("Choose a person type:");
		System.out.println("1. Clerk");
		System.out.println("2. Acrobatic");

		int type = readInt(scanner, "Enter person type (1-2): ");

		System.out.println("Enter person name: ");
		String name = scanner.nextLine();

		int age = readInt(scanner, "Enter person age: ");

		int yearsWorked = readInt(scanner, "Enter years worked: ");

		Person person = null;

		switch (type) {

		case 1:
			person = new Clerk(name, age, yearsWorked, "Clerk");
			break;

		case 2:
			person = new Acrobatic(name, age, yearsWorked, "Acrobatic");
			break;

		default:
			System.out.println("Invalid person type. Please try again.");
			return;
		}

		circus.addPerson(person);

		System.out.println("Person added successfully!");
	}

	private static void handleAddBuilding(Circus circus, Scanner scanner) {

		System.out.println("Choose a building type:");
		System.out.println("1. Arena");
		System.out.println("2. Ticketing Office");

		int type = readInt(scanner, "Enter building type (1-2): ");

		System.out.print("Enter Building Color: ");
		String color = scanner.nextLine();

		double length = readDouble(scanner, "Enter building length: ");

		double width = readDouble(scanner, "Enter building width: ");

		Building building = null;

		switch (type) {

		case 1:
			building = new Arena(color, length, width);
			break;

		case 2:
			building = new TicketingOffice(color, length, width);
			break;

		default:
			System.out.println("Invalid building type. Please try again.");
			return;
		}

		circus.addBuilding(building);

		System.out.println("Building added successfully!");
	}

	private static void handleGenerateTicket(Scanner scanner) {
		double totalAmount = 0;
		double basePrice;
		StringBuilder ticketDetails = new StringBuilder();
		boolean addMoreTickets = true;

		System.out.print("\nEnter ticket base price: ");
		basePrice = scanner.nextDouble();
		if (basePrice <= 0) {
		    System.out.println("Invalid ticket price.");
		    return;
		}
		scanner.nextLine();

		ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

		while (addMoreTickets) {
			// Select day of the week
			
			for (int i = 0; i < DayOfWeek.values().length; i++) {
				DayOfWeek day = DayOfWeek.values()[i];
				if (day.getDiscount() > 0) {
					System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
				} else {
					System.out.printf("%d. %s%n", i + 1, day);
				}
			}
			System.out.print("\nEnter your choice: ");
			int dayChoice = scanner.nextInt();
			scanner.nextLine();

			if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
				System.out.println("Invalid choice. Please select a valid day.");
				continue;
			}

			DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
			double dayDiscount = selectedDay.getDiscount();

			// Select customer type
			System.out.println("\nEnter customer type(1-4):");
			System.out.println("1. Child (10% discount)");
			System.out.println("2. Student (10% discount)");
			System.out.println("3. Adult");
			System.out.println("4. Senior (5% discount)");
			System.out.print("\nEnter your choice: ");
			int customerType = scanner.nextInt();
			scanner.nextLine();

			double customerDiscount = 0.0;
			String customerTypeName = "";
			switch (customerType) {
			case 1:
				customerDiscount = 0.10;
				customerTypeName = "child";
				break;
			case 2:
				customerDiscount = 0.10;
				customerTypeName = "student";
				break;
			case 3:
				customerTypeName = "adult";
				break;
			case 4:
				customerDiscount = 0.05;
				customerTypeName = "senior";
				break;
			default:
				System.out.println("Invalid customer type. Please try again.");
				continue;
			}

			// Select seat location
			System.out.println("\nSeat Location in the Arena:");
			System.out.println("1. Lower level");
			System.out.println("2. T-level (double ticket price)");
			System.out.println("3. Upper level (5% discount)");
			System.out.print("\nEnter your choice: ");
			int seatLocation = scanner.nextInt();
			scanner.nextLine();

			String seatLocationName = "";
			switch (seatLocation) {
			case 1:
				seatLocationName = "Lower level";
				break;
			case 2:
				seatLocationName = "T-level";
				break;
			case 3:
				seatLocationName = "Upper level";
				break;
			default:
				System.out.println("Invalid seat location. Please try again.");
				continue;
			}

			double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
			double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

			System.out.print("Enter number of tickets: ");
			int numberOfTickets = scanner.nextInt();
			if (numberOfTickets <= 0) {
			    System.out.println("Invalid number of tickets. Please try again.");
			    continue;
			}
			scanner.nextLine();
			
			// Calculate discounts and total price for this batch of tickets
			// Add to total amount
			// Calculate discounts and total price for this batch

			double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
			double discountedPrice = basePrice * (1 - totalDiscount);
			double finalTicketPrice = discountedPrice * seatMultiplier;
			double groupTotal = finalTicketPrice * numberOfTickets;

			totalAmount += groupTotal;

			// Append details of this batch
			ticketDetails.append(String.format(
					"Quantity: %d | Customer: %s | Day: %s%n" + "Discounts: Day %.0f%%, Customer %.0f%%, Seat %.0f%%%n"
							+ "Seat: %s | Price per ticket: $%.2f | Group total: $%.2f%n%n",
					numberOfTickets, customerTypeName, selectedDay, dayDiscount * 100, customerDiscount * 100,
					seatDiscount * 100, seatLocationName, finalTicketPrice, groupTotal));

			// Append details of this batch to the ticket details

			// Ask user to add more tickets
			System.out.print("\nDo you want to add more tickets? (y/n): ");
			String response = scanner.nextLine().trim().toLowerCase();
			
			while (!response.equals("y") && !response.equals("n")) {
			    System.out.print("Please enter y or n: ");
			    response = scanner.nextLine().trim().toLowerCase();
			}

			addMoreTickets = response.equals("y");
		}

		// Display ticket calculation details
		System.out.println("\nTicket Calculation Details:");
		System.out.println("---------------------------");
		System.out.println(ticketDetails);

		// Display final total amount
		System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
		System.out.println("Enjoy the show!");
	}

}
