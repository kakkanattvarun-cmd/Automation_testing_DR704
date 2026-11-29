
package org.dr704.tests;

import org.dr704.pages.Products;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSearch extends BaseTest {

    @Test
    public void searchBlueTop() {

        Products products = new Products(driver);

        products.openProductsPage();

        products.searchProduct("Blue Top");

        boolean result = products.isProductDisplayed("Blue Top");

        Assert.assertTrue(result, "Blue Top was not found!");

        System.out.println("Blue Top search passed!");
    }
}
