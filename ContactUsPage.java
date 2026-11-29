
package org.dr704.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {

    WebDriver driver;
    WebDriverWait wait;

    By name = By.name("name");
    By email = By.name("email");
    By subject = By.name("subject");
    By message = By.name("message");
    By uploadFile = By.name("upload_file");
    By submitButton = By.name("submit");
    By successMessage = By.cssSelector(".status.alert-success");

     public ContactUsPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

     public void openContactUsPage() {

        driver.get("https://automationexercise.com/contact_us");
    }

     public void fillContactForm(String userName,
            String userEmail, String userSubject,
            String userMessage) {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(name))
                .sendKeys(userName);

        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(subject).sendKeys(userSubject);
        driver.findElement(message).sendKeys(userMessage);
    }

     public void uploadSampleFile(String filePath) {

        driver.findElement(uploadFile).sendKeys(filePath);
    }

    public void submitForm() {

        wait.until(ExpectedConditions
                .elementToBeClickable(submitButton)).click();
    }

    public void acceptAlert() {

        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public String getSuccessMessage() {

        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(successMessage))
                .getText();
    }
}
