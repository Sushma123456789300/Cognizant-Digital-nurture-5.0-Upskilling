import java.util.*;
import java.util.stream.Collectors;

// Define Record (immutable data structure)
record Person(String name, int age) {}

public class RecordExample {
    public static void main(String[] args) {

        // Create Person objects using record
        List<Person> people = List.of(
                new Person("Ravi", 20),
                new Person("Anitha", 17),
                new Person("Kiran", 25),
                new Person("Bhanu", 16),
                new Person("Sita", 22)
        );

        // Print all persons
        System.out.println("All People:");
        people.forEach(System.out::println);

        // Filter using Streams (age >= 18)
        List<Person> adults = people.stream()
                .filter(p -> p.age() >= 18)
                .collect(Collectors.toList());

        System.out.println("\nAdults (Age >= 18):");
        adults.forEach(System.out::println);
    }
}