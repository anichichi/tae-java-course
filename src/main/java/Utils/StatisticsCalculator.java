package Utils;

import Data.Data;
import Data.UserStatistics;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class StatisticsCalculator {

    private StatisticsCalculator() {
    }

    public static UserStatistics calculate(List<Data.User> users) {

        // 1-3: პაროლის სიგრძის avg/min/max — ერთი გავლით
        IntSummaryStatistics passwordStats = users.stream()
                .mapToInt(user -> user.password().length())
                .summaryStatistics();

        // 4: სახელის საშუალო სიგრძე
        double avgNameLength = users.stream()
                .mapToInt(user -> user.fullName().length())
                .average()
                .orElse(0.0);

        // 5: დაჯგუფება email-ის დომენით (groupingBy)
        Map<String, Long> usersPerDomain = users.stream()
                .collect(Collectors.groupingBy(
                        StatisticsCalculator::extractDomain,
                        TreeMap::new,
                        Collectors.counting()));

        return new UserStatistics(
                users.size(),
                usersPerDomain.size(),
                passwordStats.getAverage(),
                passwordStats.getMin(),
                passwordStats.getMax(),
                avgNameLength,
                usersPerDomain);
    }

    private static String extractDomain(Data.User user) {
        String email = user.email();
        int at = email.indexOf("@");
        return at < 0 ? "unknown" : email.substring(at + 1).toLowerCase();
    }
}