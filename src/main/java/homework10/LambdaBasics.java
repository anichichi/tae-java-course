/** @author Ani Chichinadze */
package homework10;

import java.util.Comparator;
import java.util.function.Predicate;

public class LambdaBasics {
    public static void main(String[] args) {

        // 1. Runnable
        Runnable r = () -> System.out.println("Hello Lambda");
        r.run();

        // 2. Predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 5 even? " + isEven.test(5));
        System.out.println("Is 6 even? " + isEven.test(6));

        // 3. Comparator
        Comparator<String> byLength = (a, b) -> a.length() - b.length();
        System.out.println("Compare 'hi' vs 'hello': " + byLength.compare("hi", "hello"));
    }
}