import java.util.Scanner;

public class MovieDriver {

	public static void main(String[] args) {

		String movieName, movieRating, choice = "y";
		int numTicketsSold;

		// Create a new object of type Scanner that reads from the keyboard
		Scanner kb = new Scanner(System.in);

		// Create a new movie object
		Movie movieObj = new Movie();

		while (choice.equals("y")) {

			// Prompt the user to enter the title of a movie
			System.out.println("Enter the name of a movie");

			// Read in the line that the user types
			movieName = kb.nextLine();

			// Set the title in the movie object
			movieObj.setTitle(movieName);

			// Prompt the user to enter the movie's rating
			System.out.println("Enter the rating of the movie");

			// Read in the line that the user types
			movieRating = kb.nextLine();

			// Set the rating in the movie object
			movieObj.setRating(movieRating);

			// Prompt the user to enter the number of tickets sold
			System.out.println("Enter the number of tickets sold for this movie");

			// Read in the integer that the user types
			numTicketsSold = kb.nextInt();
			kb.nextLine(); // clear leftover newline

			// Set the number of tickets sold in the movie object
			movieObj.setSoldTickets(numTicketsSold);

			// Print out the information using the movie's toString method
			System.out.println(movieObj.toString());

			System.out.println("Do you want to enter another? (y or n)");
			choice = kb.nextLine();
		}
		System.out.println("Goodbye");

		// eclipse was giving me a warning saying that 'kb' is never closed
		kb.close();
		// so i closed it

		System.exit(0);
	}
}
