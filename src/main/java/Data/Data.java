package Data;

import com.github.javafaker.Faker;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Data {

    private static final Faker faker = new Faker();

    public record User(
            String fullName,
            String username,
            String email,
            String password,
            String phone,
            String address
    ) {}

    public static User randomUser() {
        String name = faker.name().fullName();
        return new User(
                name,
                faker.name().username(),
                faker.internet().emailAddress(),
                faker.internet().password(8, 16, true),
                faker.phoneNumber().cellPhone(),
                faker.address().fullAddress()
        );
    }

    public static List<User> generateUsers(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> randomUser())
                .collect(Collectors.toList());
    }
}