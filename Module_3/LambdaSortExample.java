import java.util.*;

public class LambdaSortExample {
    public static void main(String[] args) {

        // Create a List of strings
        List<String> names = new ArrayList<>();

        names.add("Zara");
        names.add("Anitha");
        names.add("Ravi");
        names.add("Kiran");
        names.add("Bhanu");

        System.out.println("Before Sorting:");
        System.out.println(names);

        // Sort using lambda expression
        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println("\nAfter Sorting:");
        System.out.println(names);
    }
}