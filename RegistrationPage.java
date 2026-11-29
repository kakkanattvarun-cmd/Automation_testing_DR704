
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {

    WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    public void signup(String name, String email) {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.name("name")))
                .sendKeys(name);

        driver.findElement(
                By.cssSelector("[data-qa='signup-email']"))
                .sendKeys(email);

        driver.findElement(
                By.cssSelector("[data-qa='signup-button']"))
                .click();
    }

    public void fillAccountInformation() {

        wait.until(ExpectedConditions
                .elementToBeClickable(
                    By.id("id_gender1")))
                .click();

        driver.findElement(By.id("password"))
                .sendKeys("Test@12345");

        new Select(driver.findElement(By.id("days")))
                .selectByVisibleText("10");

        new Select(driver.findElement(By.id("months")))
                .selectByVisibleText("May");

        new Select(driver.findElement(By.id("years")))
                .selectByVisibleText("2000");
    }

    public void fillAddressInformation() {

        driver.findElement(By.id("first_name"))
                .sendKeys("Test");

        driver.findElement(By.id("last_name"))
                .sendKeys("User");

        driver.findElement(By.id("company"))
                .sendKeys("Test Company");

        driver.findElement(By.id("address1"))
                .sendKeys("Sample Test Address");

        driver.findElement(By.id("address2"))
                .sendKeys("Test Area");

        new Select(driver.findElement(By.id("country")))
                .selectByVisibleText("India");

        driver.findElement(By.id("state"))
                .sendKeys("Maharashtra");

        driver.findElement(By.id("city"))
                .sendKeys("Mumbai");

        driver.findElement(By.id("zipcode"))
                .sendKeys("400001");

        driver.findElement(By.id("mobile_number"))
                .sendKeys("9999999999");
    }

    public void createAccount() {

        wait.until(ExpectedConditions
                .elementToBeClickable(
                    By.cssSelector(
                        "[data-qa='create-account']")))
                .click();
    }

    public boolean isAccountCreated() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                    By.cssSelector(
                        "[data-qa='account-created']")))
                .getText()
                .equalsIgnoreCase("Account Created!");
    }

    public void clickContinue() {

        wait.until(ExpectedConditions
                .elementToBeClickable(
                    By.cssSelector("[data-qa='continue-button']")))
                .click();
    }
}
