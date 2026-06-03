import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class ReflectionDemo {

    public static void main(String[] args) {
        try {
            Class<?> cls = Class.forName("Student");

            System.out.println("Methods in Student class:");

            Method[] methods = cls.getDeclaredMethods();

            for (Method method : methods) {
                System.out.print("Method: " + method.getName());

                Parameter[] params = method.getParameters();
                System.out.print(" Parameters: ");

                for (Parameter p : params) {
                    System.out.print(p.getType().getSimpleName() + " ");
                }

                System.out.println();
            }

            Object obj = cls.getDeclaredConstructor().newInstance();

            Method m = cls.getDeclaredMethod("display");
            m.invoke(obj);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}