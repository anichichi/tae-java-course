package test;

import Data.Data;
import Data.UserStatistics;
import Utils.Export.CsvExporter;
import Utils.Export.Exporter;
import Utils.Export.PdfExporter;
import Utils.Export.XlsxExporter;
import Utils.StatisticsCalculator;
import Utils.TestDataHolder;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.util.List;

public class ExportTest {

    @Test(priority = 2)
    public void allFormatsAreExported() throws Exception {

        List<Data.User> users = TestDataHolder.getUsers();
        UserStatistics stats = StatisticsCalculator.calculate(users);

        List<Exporter> exporters = List.of(
                new CsvExporter(),
                new PdfExporter(),
                new XlsxExporter());

        SoftAssert softAssert = new SoftAssert();

        for (Exporter exporter : exporters) {
            String path = "output/users" + exporter.getExtension();
            exporter.export(users, stats, path);

            System.out.println("[EXPORT] " + exporter.getFormatName() + " → " + path);

            File file = new File(path);
            softAssert.assertTrue(file.exists(),
                    exporter.getFormatName() + " არ შეიქმნა ფაილი");
            softAssert.assertTrue(Files.size(file.toPath()) > 0,
                    exporter.getFormatName() + " ცარიელი ფაილ");

            if (exporter.getExtension().equals(".xlsx")) {
                try (Workbook workbook = new XSSFWorkbook(new FileInputStream(file))) {
                    softAssert.assertEquals(workbook.getNumberOfSheets(), 2,
                            "XLSX-ს უნდა ჰქონდეს 2 sheet (Users + Statistics)");
                }
            }
        }

        softAssert.assertAll();
    }
}