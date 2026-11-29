
package org.dr704.tests;

import org.dr704.pages.Products;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Keyword {

    Products products;

    public Keyword(WebDriver driver) {

        products = new Products(driver);
    }

    public void executeKeyword(
            String keyword, String testData) {

        switch (keyword.trim().toUpperCase()) {

        case "OPEN_PRODUCTS":

            products.openProductsPage();

            break;

        case "SEARCH_PRODUCT":

            products.searchProduct(testData);

            break;

        case "VERIFY_PRODUCT":

            Assert.assertTrue(
                products.isProductDisplayed(testData),
                testData + " is not displayed"
            );

            break;

        default:

            throw new IllegalArgumentException(
                "Invalid keyword: " + keyword);
        }

        System.out.println(
                "Keyword executed: " + keyword);
    }
}
