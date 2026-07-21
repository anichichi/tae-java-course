package Utils;

import Data.Data;

import java.util.List;

public class TestDataHolder {

    private static List<Data.User> users;

    private TestDataHolder() {

    }

    public static synchronized List<Data.User> getUsers() {
        if (users == null) {
            users = Data.generateUsers(20);
            System.out.println("[DATA] გენერირდა " + users.size() + " user");
            users.stream()
                    .limit(3)
                    .forEach(u -> System.out.println("[DATA] " + u.fullName() + " | " + u.username() + " | " + u.email()));
        }
        return users;
    }
}