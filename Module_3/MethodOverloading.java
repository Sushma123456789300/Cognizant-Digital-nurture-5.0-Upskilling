public class MethodOverloading {

    // Method 1: two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Method 2: two doubles
    public static double add(double a, double b) {
        return a + b;
    }

    // Method 3: three integers
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        // Calling methods
        int sum1 = add(10, 20);
        double sum2 = add(5.5, 4.5);
        int sum3 = add(1, 2, 3);

        // Display results
        System.out.println("Sum of two integers: " + sum1);
        System.out.println("Sum of two doubles: " + sum2);
        System.out.println("Sum of three integers: " + sum3);
    }
}