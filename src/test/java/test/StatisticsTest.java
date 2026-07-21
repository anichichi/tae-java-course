package test;

import Data.Data;
import Data.UserStatistics;
import Utils.TestDataHolder;
import Utils.StatisticsCalculator;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class StatisticsTest {

    @Test(priority = 1)
    public void calculatesUserStatisticsCorrectly() {
        List<Data.User> users = TestDataHolder.getUsers();

        UserStatistics stats = StatisticsCalculator.calculate(users);

        System.out.println("[STATS] Total users: " + stats.totalUsers());
        System.out.println("[STATS] Unique domains: " + stats.uniqueDomains());
        System.out.println("[STATS] Avg password length: " + stats.avgPasswordLength());
        System.out.println("[STATS] Min/Max password length: " + stats.minPasswordLength() + " / " + stats.maxPasswordLength());
        System.out.println("[STATS] Avg name length: " + stats.avgNameLength());
        System.out.println("[STATS] Users per domain: " + stats.usersPerDomain());

        Assert.assertEquals(stats.totalUsers(), users.size(),
                "totalUsers ემთხვევა user ების საერთო რაოდენობას");
        Assert.assertTrue(stats.uniqueDomains() > 0,
                "უნიკალური დომენების რაოდენობა 0-ზე მეტია ");
        Assert.assertTrue(stats.minPasswordLength() <= stats.maxPasswordLength(),
                "min password length არ აღემატება max-ს");

        long domainCountSum = stats.usersPerDomain().values().stream()
                .mapToLong(Long::longValue)
                .sum();
        Assert.assertEquals(domainCountSum, users.size(),
                "დომენების ჯამი  ემთხვევა  user-ების საერთო რაოდენობას");
    }
}