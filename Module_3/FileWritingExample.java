import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWritingExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string to write to file: ");
        String userInput = sc.nextLine();

        try {
            // Create FileWriter object
            FileWriter writer = new FileWriter("output.txt");

            // Write user input into file
            writer.write(userInput);

            // Close the file (important)
            writer.close();

            System.out.println("Data successfully written to output.txt");

        } catch (IOException e) {
            System.out.println("An error occurred while writing to file: " + e.getMessage());
        }

        sc.close();
    }
}