public class PatternMatchingSwitch {

    static void checkObject(Object obj) {

        if (obj instanceof Integer) {
            System.out.println("Integer: " + obj);

        } else if (obj instanceof String) {
            System.out.println("String: " + obj);

        } else if (obj instanceof Double) {
            System.out.println("Double: " + obj);

        } else if (obj instanceof Boolean) {
            System.out.println("Boolean: " + obj);

        } else if (obj == null) {
            System.out.println("Object is null");

        } else {
            System.out.println("Unknown type: " + obj.getClass().getName());
        }
    }

    public static void main(String[] args) {
        checkObject(100);
        checkObject("Hello");
        checkObject(10.5);
        checkObject(true);
        checkObject(null);
    }
}