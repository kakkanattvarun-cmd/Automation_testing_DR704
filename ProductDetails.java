
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetails{

    WebDriver driver;
    WebDriverWait wait;


    By productName = By.cssSelector(".product-information h2");
    By productPrice = By.cssSelector(".product-information span span");
    By availability = By.xpath("//div[@class='product-information']"+ "//p[contains(.,'Availability')]");
    By quantity = By.id("quantity");
    By addToCartButton = By.cssSelector("button.cart");
    By cartModal = By.id("cartModal");
    By viewCart = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetails(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public String getProductName() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productName))
                .getText();
    }

    public String getProductPrice() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productPrice))
                .getText();
    }

    public boolean isAvailabilityVisible() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(availability))
                .isDisplayed();
    }

    public void setQuantity(int qty) {

        WebElement quantityBox = wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(quantity));

        quantityBox.clear();

        quantityBox.sendKeys(String.valueOf(qty));
    }

    public void addToCart() {

        wait.until(ExpectedConditions
                .elementToBeClickable(addToCartButton))
                .click();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(cartModal));
    }

     public void clickViewCart() {

        wait.until(ExpectedConditions
                .elementToBeClickable(viewCart))
                .click();
    }
}
