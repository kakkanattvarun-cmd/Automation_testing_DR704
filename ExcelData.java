package org.dr704.tests;

import org.dr704.utils.Excel;
import org.testng.annotations.DataProvider;

public class ExcelData {

    @DataProvider(name = "searchData")
    public static Object[][] getSearchData() {

        return Excel.readExcelData();
    }
}
