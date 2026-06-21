/** @author Ani Chichinadze */
package homework10;

import java.util.List;
import java.util.stream.Collectors;

public class MethodRef {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Beka", "Cita");

        // 1. System.out::println
        names.forEach(System.out::println);

        // 2. String::toUpperCase
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(upper);

        // 3. Integer::parseInt
        List<String> strNums = List.of("1", "2", "3");
        List<Integer> parsed = strNums.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        System.out.println(parsed);
    }
}