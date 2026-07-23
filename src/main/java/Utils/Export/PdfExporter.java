package Utils.Export;

import Data.Data;
import Data.UserStatistics;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class PdfExporter implements Exporter {

    @Override
    public void export(List<Data.User> users, UserStatistics stats, String filepath) throws Exception {

        Path path = Path.of(filepath);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, new FileOutputStream(filepath));
        document.open();

        // --- სათაური ---
        Paragraph title = new Paragraph("SauceDemo Generated Users Report",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16));
        title.setSpacingAfter(12);
        document.add(title);

        // --- ცხრილი 1: Generated Users ---
        PdfPTable usersTable = new PdfPTable(6);
        usersTable.setWidthPercentage(100);

        addHeaderCell(usersTable, "Full Name");
        addHeaderCell(usersTable, "Username");
        addHeaderCell(usersTable, "Email");
        addHeaderCell(usersTable, "Password");
        addHeaderCell(usersTable, "Phone");
        addHeaderCell(usersTable, "Address");

        for (Data.User user : users) {
            usersTable.addCell(user.fullName());
            usersTable.addCell(user.username());
            usersTable.addCell(user.email());
            usersTable.addCell(user.password());
            usersTable.addCell(user.phone());
            usersTable.addCell(user.address());
        }

        document.add(usersTable);

        // --- ცხრილი 2: Statistics Summary ---
        Paragraph statsTitle = new Paragraph("Statistics Summary",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12));
        statsTitle.setSpacingBefore(20);
        statsTitle.setSpacingAfter(8);
        document.add(statsTitle);

        PdfPTable statsTable = new PdfPTable(2);
        statsTable.setWidthPercentage(60);
        statsTable.setHorizontalAlignment(Element.ALIGN_LEFT);

        addStatsRow(statsTable, "Total Users", String.valueOf(stats.totalUsers()));
        addStatsRow(statsTable, "Unique Email Domains", String.valueOf(stats.uniqueDomains()));
        addStatsRow(statsTable, "Avg Password Length", String.format("%.2f", stats.avgPasswordLength()));
        addStatsRow(statsTable, "Min / Max Password Length",
                stats.minPasswordLength() + " / " + stats.maxPasswordLength());
        addStatsRow(statsTable, "Avg Full Name Length", String.format("%.2f", stats.avgNameLength()));

        document.add(statsTable);

        // --- ქვეცხრილი: დომენების განაწილება ---
        Paragraph domainTitle = new Paragraph("Domain Distribution",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11));
        domainTitle.setSpacingBefore(16);
        domainTitle.setSpacingAfter(6);
        document.add(domainTitle);

        PdfPTable domainTable = new PdfPTable(3);
        domainTable.setWidthPercentage(60);
        domainTable.setHorizontalAlignment(Element.ALIGN_LEFT);

        addHeaderCell(domainTable, "Domain");
        addHeaderCell(domainTable, "Count");
        addHeaderCell(domainTable, "Percentage");

        for (Map.Entry<String, Long> entry : stats.usersPerDomain().entrySet()) {
            domainTable.addCell(entry.getKey());
            domainTable.addCell(String.valueOf(entry.getValue()));
            domainTable.addCell(String.format("%.2f%%", stats.domainPercentage(entry.getKey())));
        }

        document.add(domainTable);

        document.close();
    }

    private void addHeaderCell(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10)));
        cell.setBackgroundColor(java.awt.Color.LIGHT_GRAY);
        table.addCell(cell);
    }

    private void addStatsRow(PdfPTable table, String label, String value) {
        table.addCell(label);
        table.addCell(value);
    }

    @Override
    public String getExtension() {
        return ".pdf";
    }

    @Override
    public String getFormatName() {
        return "PDF";
    }
}