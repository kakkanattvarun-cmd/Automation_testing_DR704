
package org.dr704.tests;

import org.dr704.pages.CartPage;
import org.dr704.pages.Products;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyMultipleProductsInCart() {

        Products products = new Products(driver);
        CartPage cart = new CartPage(driver);

      
        products.openProductsPage();
        products.searchProduct("Blue Top");
        products.addProductToCart("Blue Top");
        products.continueShopping();

        products.openProductsPage();
        products.searchProduct("Men Tshirt");
        products.addProductToCart("Men Tshirt");
        products.continueShopping();

        cart.openCartPage();

        Assert.assertTrue(
                cart.isProductPresent("Blue Top"),
                "Blue Top is missing from cart");

        Assert.assertTrue(
                cart.isProductPresent("Men Tshirt"),
                "Men Tshirt is missing from cart");

        Assert.assertEquals(
                cart.getQuantity("Blue Top"), 1,
                "Blue Top quantity is incorrect");

        Assert.assertEquals(
                cart.getQuantity("Men Tshirt"), 1,
                "Men Tshirt quantity is incorrect");

        Assert.assertEquals(
                cart.getTotal("Blue Top"),
                cart.getPrice("Blue Top")
                * cart.getQuantity("Blue Top"),
                "Blue Top total is incorrect");

        Assert.assertEquals(
                cart.getTotal("Men Tshirt"),
                cart.getPrice("Men Tshirt")
                * cart.getQuantity("Men Tshirt"),
                "Men Tshirt total is incorrect");

        System.out.println("T04 - Cart Test PASSED");
    }
}
