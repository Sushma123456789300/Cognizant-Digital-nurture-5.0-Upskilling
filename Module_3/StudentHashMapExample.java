import java.util.HashMap;
import java.util.Scanner;

public class StudentHashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students do you want to add? ");
        int n = sc.nextInt();

        // Add entries to HashMap
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            students.put(id, name);
        }

        // Display all entries
        System.out.println("\nAll Student Records:");
        for (Integer id : students.keySet()) {
            System.out.println("ID: " + id + " -> Name: " + students.get(id));
        }

        // Search by ID
        System.out.print("\nEnter ID to search: ");
        int searchId = sc.nextInt();

        if (students.containsKey(searchId)) {
            System.out.println("Student Name: " + students.get(searchId));
        } else {
            System.out.println("Student ID not found!");
        }

        sc.close();
    }
}