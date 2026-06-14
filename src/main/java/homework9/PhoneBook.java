/* @author ანი ჭიჭინაძე */

package homework9;

import java.util.HashMap;

public class PhoneBook {
    static HashMap<String, String> phoneBook = new HashMap<>();

    static String findPhone(String name) {
        if (phoneBook.containsKey(name)) {
            return phoneBook.get(name);
        }
        return "არ მოიძებნა";
    }

    public static void main(String[] args) {
        phoneBook.put("Ani", "555123456");
        phoneBook.put("Anna", "555000111");
        phoneBook.put("Beka", "555222333");
        phoneBook.put("Giorgi", "555444555");

        System.out.println(findPhone("Ani"));
        System.out.println(findPhone("Nino"));

        for (String key : phoneBook.keySet()) {
            System.out.println(key + ": " + phoneBook.get(key));
        }
    }
}