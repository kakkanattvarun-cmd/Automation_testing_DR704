
package org.dr704.utils;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class KeywordReader {

    public static String[][] readKeywords()
            throws Exception {

        InputStream file = KeywordReader.class
                .getClassLoader()
                .getResourceAsStream(
                    "testdata/KeywordData.xlsx");

        if (file == null) {

            throw new IllegalStateException(
                    "KeywordData.xlsx not found");
        }

        try (InputStream input = file;
             Workbook workbook =
                     WorkbookFactory.create(input)) {

            Sheet sheet = workbook.getSheet("Keywords");

            if (sheet == null) {

                throw new IllegalStateException(
                        "Keywords sheet not found");
            }

            int rows = sheet.getLastRowNum();

            String[][] data = new String[rows][3];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= rows; i++) {

                Row row = sheet.getRow(i);

                if (row == null) {

                    throw new IllegalStateException(
                            "Empty Excel row: " + (i + 1));
                }

                for (int j = 0; j < 3; j++) {

                    data[i - 1][j] = formatter
                            .formatCellValue(row.getCell(j));
                }
            }

            return data;
        }
    }
}
