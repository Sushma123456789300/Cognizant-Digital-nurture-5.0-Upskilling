import java.util.ArrayList;
import java.util.Scanner;

public class StudentListExample {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Add names to ArrayList
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name " + (i + 1) + ": ");
            String name = sc.nextLine();
            students.add(name);
        }

        // Display all names
        System.out.println("\nStudent List:");
        for (String name : students) {
            System.out.println(name);
        }

        sc.close();
    }
}