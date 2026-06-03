public class OperatorPrecedence {
    public static void main(String[] args) {

        // Expression 1
        int result1 = 10 + 5 * 2;
        System.out.println("Result of 10 + 5 * 2 = " + result1);

        // Expression 2
        int result2 = (10 + 5) * 2;
        System.out.println("Result of (10 + 5) * 2 = " + result2);

        // Expression 3
        int result3 = 20 - 4 * 3 + 2;
        System.out.println("Result of 20 - 4 * 3 + 2 = " + result3);

        // Expression 4
        int result4 = (20 - 4) * (3 + 2);
        System.out.println("Result of (20 - 4) * (3 + 2) = " + result4);
    }
}