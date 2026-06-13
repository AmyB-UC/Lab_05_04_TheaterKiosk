import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Declare variables for age and trash
        int age = 0;
        String trash = "";

        // Prompt the user to enter their age
        System.out.print("Enter your age: ");

        // Check if the input is a valid integer
        if (in.hasNextInt())
        {
            // Read in the age
            age = in.nextInt();
            in.nextLine(); // clear the buffer

            // If age is 21 or older, display wrist band message
            if (age >= 21)
            {
                System.out.println("You get a paper wrist band!");
            }
            // Otherwise the program does nothing
        }
        else
        {
            // Input was not a valid integer
            trash = in.nextLine();
            System.out.println("Invalid input. Please run again.");
        }
    }
}