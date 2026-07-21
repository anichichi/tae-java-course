package Data;

import java.util.Map;

public record UserStatistics(
        int totalUsers,
        int uniqueDomains,
        double avgPasswordLength,
        int minPasswordLength,
        int maxPasswordLength,
        double avgNameLength,
        Map<String, Long> usersPerDomain
) {
    public double domainPercentage(String domain) {
        return usersPerDomain.getOrDefault(domain, 0L) * 100.0 / totalUsers;
    }
}