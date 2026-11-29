
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(30));
    }

    public void openCartPage() {

        driver.get("https://automationexercise.com/view_cart");
    }

    private By productRow(String productName) {

        return By.xpath(
            "//tr[.//td[contains(@class,'cart_description')]"
            + "//a[normalize-space()='" + productName + "']]"
        );
    }

    public boolean isProductPresent(String productName) {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    productRow(productName)))
                .isDisplayed();
    }

    public int getQuantity(String productName) {

        WebElement row = wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    productRow(productName)));

        String quantity = row.findElement(
                By.cssSelector(".cart_quantity button"))
                .getText();

        return Integer.parseInt(quantity.trim());
    }

    public int getPrice(String productName) {

        WebElement row = wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    productRow(productName)));

        String price = row.findElement(
                By.cssSelector(".cart_price p"))
                .getText();

        return Integer.parseInt(
                price.replaceAll("[^0-9]", ""));
    }

    public int getTotal(String productName) {

        WebElement row = wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    productRow(productName)));

        String total = row.findElement(
                By.cssSelector(".cart_total_price"))
                .getText();

        return Integer.parseInt(
                total.replaceAll("[^0-9]", ""));
    }
    
    public void removeProduct(String productName) {

        WebElement row = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                productRow(productName)));

        WebElement deleteButton = row.findElement(
            By.cssSelector("a.cart_quantity_delete"));

        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(productRow(productName)));
        System.out.println(productName + " removed successfully");
    }
    
    public boolean isProductRemoved(String productName) {

        return wait.until(ExpectedConditions.invisibilityOfElementLocated(productRow(productName)));
    }
    
    public boolean isCartEmpty() {

        By emptyCartMessage = By.xpath("//b[normalize-space()='Cart is empty!']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
    }
    
    public void proceedToCheckout() {

        By checkoutButton = By.xpath(
            "//a[normalize-space()='Proceed To Checkout']"
        );

        wait.until(ExpectedConditions
                .elementToBeClickable(checkoutButton))
                .click();

        System.out.println("Checkout button clicked");
    }
    
    public boolean isRegisterLoginPopupDisplayed() {

        By registerLogin = By.xpath(
            "//div[@id='checkoutModal']//a[contains(@href,'login')]"
        );

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(registerLogin))
                .isDisplayed();
    }
    
    public void clickRegisterLogin() {

        By registerLogin = By.xpath(
            "//div[@id='checkoutModal']//a[contains(@href,'login')]"
        );

        wait.until(ExpectedConditions
                .elementToBeClickable(registerLogin))
                .click();
    }
    
}
