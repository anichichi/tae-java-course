/** @author Ani Chichinadze */
package homework10;

import java.lang.reflect.Method;

public class AnnotationDemo {

    @AuthorAnnotation(name = "Ani Chichinadze")
    public void firstMethod() {
        System.out.println("First method");
    }

    @AuthorAnnotation(name = "Beka Beridze", date = "2024-01-01")
    public void secondMethod() {
        System.out.println("Second method");
    }

    public static void main(String[] args) throws Exception {
        Class<?> clazz = AnnotationDemo.class;
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AuthorAnnotation.class)) {
                AuthorAnnotation a = method.getAnnotation(AuthorAnnotation.class);
                System.out.println(method.getName() + " → author: " + a.name() + ", date: " + a.date());
            }
        }
    }
}