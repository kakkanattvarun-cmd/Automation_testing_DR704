
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Products {

    WebDriver driver;
    WebDriverWait wait;

    
    By productsLink = By.cssSelector("a[href='/products']");
    By searchBox = By.id("search_product");
    By searchButton = By.id("submit_search");
    By productNames = By.cssSelector(".productinfo p");

    
    public Products(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

   
    public void openProductsPage() {

        driver.get("https://automationexercise.com/products");
    }

    
    public void searchProduct(String productName) {

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();

        search.sendKeys(productName);

        driver.findElement(searchButton).click();
    }

    
    public boolean isProductDisplayed(String expectedProduct) {

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        for (WebElement product : driver.findElements(productNames)) {

            if (product.getText().trim().equalsIgnoreCase(expectedProduct)) {

                return true;
            }
        }

        return false;
    }
    
    public void addProductToCart(String productName) {

        By productCard = By.xpath(
            "//div[contains(@class,'product-image-wrapper')]"
            + "[.//div[contains(@class,'productinfo')]"
            + "//p[normalize-space()='" + productName + "']]");

        WebElement product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(productCard));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});",product);

        Actions actions = new Actions(driver);

        actions.moveToElement(product).perform();

        WebElement addButton = product.findElement(
            By.cssSelector(".product-overlay .add-to-cart"));

        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cartModal")));
    }
    
    public void continueShopping() {

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cartModal .close-modal"))).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("cartModal")));
    }
    

public void openProductDetails(String productName) {

    By viewProduct = By.xpath(
        "//div[contains(@class,'product-image-wrapper')]"
        + "[.//div[contains(@class,'productinfo')]"
        + "//p[normalize-space()='" + productName + "']]"
        + "//a[contains(@href,'/product_details/')]"
    );

    WebElement element = wait.until(
        ExpectedConditions.elementToBeClickable(viewProduct)
    );

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript(
        "arguments[0].scrollIntoView({block:'center'});",
        element
    );

    try {

        element.click();

    } catch (ElementClickInterceptedException e) {

        js.executeScript("arguments[0].click();", element);
    }

    wait.until(ExpectedConditions
            .urlContains("/product_details/"));

    System.out.println("Product details opened successfully");
}

}
