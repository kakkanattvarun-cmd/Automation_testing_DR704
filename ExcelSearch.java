package org.dr704.tests;

import org.dr704.pages.Products;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExcelSearch extends BaseTest {

    @Test(dataProvider = "searchData",
          dataProviderClass = ExcelData.class)

    public void searchProductFromExcel(
            String caseId,
            String searchTerm,
            String expectedProduct) {

        System.out.println("Executing: " + caseId);
        System.out.println("Search term: " + searchTerm);

        Products products = new Products(driver);

        products.openProductsPage();

        products.searchProduct(searchTerm);

        boolean result = products.isProductDisplayed(expectedProduct);

        Assert.assertTrue(
                result,
                caseId + " - Expected product not found: " + expectedProduct
        );

        System.out.println(caseId + " PASSED");
    }
}
