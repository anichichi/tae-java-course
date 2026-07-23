package Utils.Export;

import Data.Data;
import Data.UserStatistics;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class CsvExporter implements Exporter {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void export(List<Data.User> users, UserStatistics stats, String filepath) throws IOException {

        Path path = Path.of(filepath);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        List<Data.User> sortedUsers = users.stream()
                .sorted(Comparator.comparing(Data.User::fullName))
                .toList();

        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path))) {


            writer.println("# Generated: " + LocalDateTime.now().format(TIMESTAMP_FORMAT));
            writer.println("# Total records: " + users.size());

            writer.println("ID,FullName,UserName,Email,EmailDomain,PasswordLength,Password,Phone,Address");


            int id = 1;
            for (Data.User user : sortedUsers) {
                String emailDomain = extractDomain(user.email());
                int passwordLength = user.password().length();

                writer.println(String.join(",",
                        String.valueOf(id++),
                        escape(user.fullName()),
                        escape(user.username()),
                        escape(user.email()),
                        escape(emailDomain),
                        String.valueOf(passwordLength),
                        escape(user.password()),
                        escape(user.phone()),
                        escape(user.address())
                ));
            }

            writer.println("# --- SUMMARY ---");
            writer.println("# Total users," + stats.totalUsers());
            writer.println("# Unique domains," + stats.uniqueDomains());
            writer.println("# Avg password length," + String.format("%.2f", stats.avgPasswordLength()));
            writer.println("# Most common domain," + mostCommonDomain(stats));
        }
    }

    private String mostCommonDomain(UserStatistics stats) {
        return stats.usersPerDomain().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " (" + entry.getValue() + ")")
                .orElse("N/A");
    }

    private String extractDomain(String email) {
        int at = email.indexOf("@");
        return at < 0 ? "unknown" : email.substring(at + 1).toLowerCase();
    }

    private String escape(String value) {
        if (value == null) return "";
        boolean needsQuoting = value.contains(",") || value.contains("\"") || value.contains("\n");
        String escaped = value.replace("\"", "\"\"");
        return needsQuoting ? "\"" + escaped + "\"" : escaped;
    }

    @Override
    public String getExtension() {
        return ".csv";
    }

    @Override
    public String getFormatName() {
        return "CSV";
    }
}