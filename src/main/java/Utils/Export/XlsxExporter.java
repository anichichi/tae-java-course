package Utils.Export;

import Data.Data;
import Data.UserStatistics;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class XlsxExporter implements Exporter {

    @Override
    public void export(List<Data.User> users, UserStatistics stats, String filepath) throws Exception {

        Path path = Path.of(filepath);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (Workbook workbook = new XSSFWorkbook()) {

            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle decimalStyle = workbook.createCellStyle();
            decimalStyle.setDataFormat(workbook.createDataFormat().getFormat("0.00"));

            writeUsersSheet(workbook, users, headerStyle);
            writeStatisticsSheet(workbook, stats, headerStyle, decimalStyle);

            try (FileOutputStream out = new FileOutputStream(filepath)) {
                workbook.write(out);
            }
        }
    }

    private void writeUsersSheet(Workbook workbook, List<Data.User> users, CellStyle headerStyle) {
        Sheet sheet = workbook.createSheet("Users");

        String[] headers = {"Full Name", "Username", "Email", "Password", "Phone", "Address"};
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            createStyledCell(headerRow, i, headers[i], headerStyle);
        }

        int rowIdx = 1;
        for (Data.User user : users) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(user.fullName());
            row.createCell(1).setCellValue(user.username());
            row.createCell(2).setCellValue(user.email());
            row.createCell(3).setCellValue(user.password());
            row.createCell(4).setCellValue(user.phone());
            row.createCell(5).setCellValue(user.address());
        }

        sheet.createFreezePane(0, 1);
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    private void writeStatisticsSheet(Workbook workbook, UserStatistics stats,
                                      CellStyle headerStyle, CellStyle decimalStyle) {
        Sheet sheet = workbook.createSheet("Statistics");

        int rowIdx = 0;

        // --- ბლოკი 1: მეტრიკები ---
        Row head = sheet.createRow(rowIdx++);
        createStyledCell(head, 0, "Metric", headerStyle);
        createStyledCell(head, 1, "Value", headerStyle);

        rowIdx = addMetric(sheet, rowIdx, "Total Users", stats.totalUsers());
        rowIdx = addMetric(sheet, rowIdx, "Unique Email Domains", stats.uniqueDomains());
        rowIdx = addMetric(sheet, rowIdx, "Min Password Length", stats.minPasswordLength());
        rowIdx = addMetric(sheet, rowIdx, "Max Password Length", stats.maxPasswordLength());

        rowIdx = addDecimalMetric(sheet, rowIdx, "Avg Password Length", stats.avgPasswordLength(), decimalStyle);
        rowIdx = addDecimalMetric(sheet, rowIdx, "Avg Full Name Length", stats.avgNameLength(), decimalStyle);

        rowIdx++; // ცარიელი გამყოფი ხაზი

        // --- ბლოკი 2: დომენების განაწილება ---
        Row domainHead = sheet.createRow(rowIdx++);
        createStyledCell(domainHead, 0, "Domain", headerStyle);
        createStyledCell(domainHead, 1, "Count", headerStyle);
        createStyledCell(domainHead, 2, "Percentage", headerStyle);

        for (Map.Entry<String, Long> entry : stats.usersPerDomain().entrySet()) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(entry.getKey());
            row.createCell(1).setCellValue(entry.getValue());

            Cell pct = row.createCell(2);
            pct.setCellValue(stats.domainPercentage(entry.getKey()));
            pct.setCellStyle(decimalStyle);
        }

        sheet.createFreezePane(0, 1);
        for (int i = 0; i < 3; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    private int addMetric(Sheet sheet, int rowIdx, String label, double value) {
        Row row = sheet.createRow(rowIdx);
        row.createCell(0).setCellValue(label);
        row.createCell(1).setCellValue(value);
        return rowIdx + 1;
    }

    private int addDecimalMetric(Sheet sheet, int rowIdx, String label, double value, CellStyle decimalStyle) {
        Row row = sheet.createRow(rowIdx);
        row.createCell(0).setCellValue(label);
        Cell cell = row.createCell(1);
        cell.setCellValue(value);
        cell.setCellStyle(decimalStyle);
        return rowIdx + 1;
    }

    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        style.setFont(boldFont);
        return style;
    }

    private void createStyledCell(Row row, int col, String text, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(text);
        cell.setCellStyle(style);
    }

    @Override
    public String getExtension() {
        return ".xlsx";
    }

    @Override
    public String getFormatName() {
        return "XLSX";
    }
}