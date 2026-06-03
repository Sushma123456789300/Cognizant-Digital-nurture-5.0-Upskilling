public class TypeCastingExample {
    public static void main(String[] args) {

        // double value
        double doubleValue = 45.78;

        // double to int (explicit casting)
        int intValue = (int) doubleValue;

        System.out.println("Original double value: " + doubleValue);
        System.out.println("After casting to int: " + intValue);

        // int value
        int number = 25;

        // int to double (implicit casting)
        double convertedDouble = number;

        System.out.println("Original int value: " + number);
        System.out.println("After converting to double: " + convertedDouble);
    }
}