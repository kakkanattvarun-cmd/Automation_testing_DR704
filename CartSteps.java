
package org.dr704.stepdefinitions;

import java.util.UUID;

import org.dr704.base.DriverFactory;
import org.dr704.pages.Products;
import org.dr704.pages.RegistrationPage;
import org.dr704.pages.CartPage;
import org.dr704.pages.CheckoutPage;
import org.dr704.pages.ProductDetails;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class CartSteps {

    WebDriver driver;

    Products products;
    ProductDetails details;
    CartPage cart;
    RegistrationPage registration;
    CheckoutPage checkout;

    @Given("the user is on the Automation Exercise website")
    public void openWebsite() {

        driver = DriverFactory.getDriver();
        products = new Products(driver);
        details = new ProductDetails(driver);
        cart = new CartPage(driver);
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise.com"));
    }

    @When("the user searches for {string}")
    public void searchProduct(String productName) {

        products.openProductsPage();
        products.searchProduct(productName);
    }

    @When("the user opens the product details of {string}")
    public void openProductDetails(String productName) {

        products.openProductDetails(productName);
    }

    @When("the user sets the product quantity to {int}")
    public void setProductQuantity(int quantity) {

        details.setQuantity(quantity);
    }

    @When("the user adds the product to the cart")
    public void addProductToCart() {

        details.addToCart();
        details.clickViewCart();
    }

    @Then("the cart should contain {string}")
    public void verifyProductInCart(String productName) {

        Assert.assertTrue(cart.isProductPresent(productName),productName + " is missing from cart");
    }

    @Then("the quantity of {string} should be {int}")
    public void verifyQuantity(
            String productName, int expectedQuantity) {

        Assert.assertEquals(cart.getQuantity(productName),expectedQuantity,"Product quantity is incorrect");
        System.out.println("B01 - Product quantity verified successfully");
    }
    
    @When("the user removes {string} from the cart")
    public void removeProduct(String productName) {
        cart.removeProduct(productName);
    }

    @Then("{string} should not be present in the cart")
    public void verifyProductRemoved(String productName) {

        Assert.assertTrue(cart.isProductRemoved(productName),"Product was not removed");
    }

    @Then("the shopping cart should be empty")
    public void verifyEmptyCart() {

        Assert.assertTrue(cart.isCartEmpty(),"Cart is not empty");
        System.out.println("B02 - PASSED");
    }
    
    @When("the user proceeds to checkout")
    public void proceedToCheckout() {

        cart.proceedToCheckout();
    }

    @Then("the Register Login popup should be displayed")
    public void verifyRegisterLoginPopup() {

        Assert.assertTrue(
            cart.isRegisterLoginPopupDisplayed(),
            "Register/Login popup is not displayed"
        );

        System.out.println("B03 - Guest Checkout PASSED");
    }
    

@When("the user clicks Register Login")
public void clickRegisterLogin() {

    cart.clickRegisterLogin();

    registration = new RegistrationPage(driver);
}

@When("the user registers a new account")
public void registerNewAccount() {

    String email = "dr704."
            + UUID.randomUUID().toString()
            + "@example.com";

    registration.signup("Test User", email);

    registration.fillAccountInformation();

    registration.fillAddressInformation();

    registration.createAccount();
}

@Then("the account should be created successfully")
public void verifyAccountCreated() {

    Assert.assertTrue(
        registration.isAccountCreated(),
        "Account creation failed"
    );

    System.out.println("Account created successfully");
}

@When("the user continues to the shopping cart")
public void continueToCart() {

    registration.clickContinue();

    cart.openCartPage();

    checkout = new CheckoutPage(driver);
}

@Then("the delivery and billing addresses should be displayed")
public void verifyAddresses() {

    Assert.assertTrue(
        checkout.isDeliveryAddressDisplayed(),
        "Delivery address is incorrect"
    );

    Assert.assertTrue(
        checkout.isBillingAddressDisplayed(),
        "Billing address is incorrect"
    );
}

@Then("the order review should contain {string}")
public void verifyOrderReview(String productName) {

    Assert.assertTrue(
        checkout.isProductDisplayed(productName),
        "Product missing from order review"
    );
}

@When("the user places the order")
public void placeOrder() {

    checkout.enterComment("Automation Test Order");

    checkout.placeOrder();
}

@When("the user enters dummy payment details")
public void enterPaymentDetails() {

    checkout.enterPaymentDetails();
}

@When("the user confirms the payment")
public void confirmPayment() {

    checkout.confirmPayment();
}

@Then("the order should be placed successfully")
public void verifyOrderPlaced() {

    Assert.assertTrue(
        checkout.isOrderPlaced(),
        "Order confirmation failed"
    );

    System.out.println("B04 - Checkout and Payment PASSED");
}

}
