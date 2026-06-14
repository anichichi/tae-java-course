/* @author ანი ჭიჭინაძე */
package homework9;

import java.util.ArrayList;
import java.util.List;

public class ListUtilities {

    static <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    static <T> T getFirst(List<T> list) {
        return list.get(0);
    }

    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("Hello");
        strings.add("World");
        strings.add("Java");

        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);
        integers.add(3);

        printList(strings);
        printList(integers);

        System.out.println("First String: " + getFirst(strings));
        System.out.println("First Integer: " + getFirst(integers));
    }
}