/* @author ანი ჭიჭინაძე */

package homework9;

import java.util.ArrayList;

public class NamesList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Ani");
        names.add("bani");
        names.add("nabi");
        names.add("fili");
        names.add("vivi");
        System.out.println("Size: " + names.size());
        System.out.println("First: " + names.get(0) + ", Last: " + names.get(names.size() - 1));

        names.remove(2);

        System.out.println("Contains Ani? " + names.contains("Ani"));
        for (String name : names) {
            System.out.println(name);

        }
    }
}
