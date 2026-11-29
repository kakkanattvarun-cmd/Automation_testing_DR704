
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    public boolean isDeliveryAddressDisplayed() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.id("address_delivery")))
                .getText()
                .contains("Sample Test Address");
    }

    public boolean isBillingAddressDisplayed() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.id("address_invoice")))
                .getText()
                .contains("Sample Test Address");
    }

    public boolean isProductDisplayed(String productName) {

        By product = By.xpath(
            "//td[contains(@class,'cart_description')]"
            + "//a[normalize-space()='" + productName + "']"
        );

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(product))
                .isDisplayed();
    }

    public void enterComment(String comment) {

        driver.findElement(By.name("message"))
                .sendKeys(comment);
    }

    public void placeOrder() {

        wait.until(ExpectedConditions
                .elementToBeClickable(
                    By.xpath(
                        "//a[normalize-space()='Place Order']")))
                .click();
    }

    public void enterPaymentDetails() {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.name("name_on_card")))
                .sendKeys("Test User");

        driver.findElement(By.name("card_number"))
                .sendKeys("4111111111111111");

        driver.findElement(By.name("cvc"))
                .sendKeys("123");

        driver.findElement(By.name("expiry_month"))
                .sendKeys("12");

        driver.findElement(By.name("expiry_year"))
                .sendKeys("2030");
    }

    public void confirmPayment() {

        wait.until(ExpectedConditions
                .elementToBeClickable(
                    By.id("submit")))
                .click();
    }

    public boolean isOrderPlaced() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.cssSelector("[data-qa='order-placed']")))
                .getText()
                .equalsIgnoreCase("Order Placed!");
    }
}
