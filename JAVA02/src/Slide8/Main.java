package Slide8;

import java.lang.reflect.Method;

public class Main {

    public static void main(String[] args) {

        try {
            for (Method m : Student.class.getDeclaredMethods()) {

                if (m.isAnnotationPresent(MyAnnotation.class)) {
                    System.out.println("Method có annotation: " + m.getName());
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}