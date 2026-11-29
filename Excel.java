
package org.dr704.utils;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel {

    public static Object[][] readExcelData() {

        List<Object[]> data = new ArrayList<>();

        try (InputStream input = Excel.class.getClassLoader().getResourceAsStream("testdata/TestData.xlsx")) {

            if (input == null) {
                throw new RuntimeException("TestData.xlsx not found!");
            }

            Workbook workbook = WorkbookFactory.create(input);

            Sheet sheet = workbook.getSheet("Search");

            if (sheet == null) {
                throw new RuntimeException("Search sheet not found!");
            }

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String caseId = formatter.formatCellValue(row.getCell(0));
                String searchTerm = formatter.formatCellValue(row.getCell(1));
                String expectedProduct = formatter.formatCellValue(row.getCell(2));

                data.add(new Object[] {
                        caseId,
                        searchTerm,
                        expectedProduct
                });
            }

            workbook.close();

        } catch (Exception e) {

            throw new RuntimeException("Failed to read Excel data", e);
        }

        return data.toArray(new Object[0][]);
    }
}
