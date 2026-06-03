import java.util.*;
import java.util.stream.Collectors;

public class StreamEvenNumbers {
    public static void main(String[] args) {

        // Create a List of integers
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 33, 40, 41, 50);

        System.out.println("Original List:");
        System.out.println(numbers);

        // Use Stream API to filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("\nEven Numbers:");
        System.out.println(evenNumbers);
    }
}