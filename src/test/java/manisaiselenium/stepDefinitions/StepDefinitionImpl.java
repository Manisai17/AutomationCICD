package manisaiselenium.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import manisaiselenium.TestComponents.BaseTest;
import manisaiselenium.pageobjects.CartPage;
import manisaiselenium.pageobjects.CheckoutPage;
import manisaiselenium.pageobjects.ConfirmationPage;
import manisaiselenium.pageobjects.LandingPage;
import manisaiselenium.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {

    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationpage;

    @Given("I landed on Ecommerce Page")
    // writing here given line from cucumber and below method will automatically
    // execute when that line call
    public void I_landed_on_Ecommerce_Page() throws IOException {

        landingPage = launchApplication();
        // launchApplication return landing page object
    }

    // Given Logged in with username and password

    @Given("^Logged in with username (.+) and password (.+)$")
    // (.+) regular expression starting with ^ and ends with
    // $ refers to any character that can be string int
    // anything that passed from run time
    public void logged_in_username_and_password(
            String username, String password) {

        // from submit order test
        // ProductCatalogue productCatalogue =
        // landingpage.loginApplication(input.get("email"), input.get("password"));

        productCatalogue = landingPage.loginApplication(username, password);
    }

    @When("I add product {string} to Cart")
    public void i_add_product_to_cart(String productName)
            throws InterruptedException {

        // Get product list from ProductCatalogue
        List<WebElement> products = productCatalogue.getProductList();

        // Add product coming from Scenario Outline Examples
        productCatalogue.addProductToCart(productName);
    }

    // And Checkout <productName> and submit the order
    // AND is conjunction here and
    // prev is when so we can use when here or @and also
    @When("Checkout {string} and submit the order")
    public void checkout_submit_order(String productName) {

        CartPage cartpage = productCatalogue.goToCartPage();

        Boolean match = cartpage.VerifyProductDisplay(productName);

        Assert.assertTrue(match);

        CheckoutPage checkoutpage = cartpage.goToCheckout();

        checkoutpage.Selectcountry("india");

        confirmationpage = checkoutpage.submitOrder();
    }

    // Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
    // THANKYOU FOR THE ORDER message is coming from step

    @Then("{string} message is displayed on ConfirmationPage")
    // expecting some run time variable is coming as String
    // so placed in variable {string}

    // no (.+) here because it is not coming from examples data
    // it is coming from step definition itself
    public void message_displayed_confirmationPage(String string) {

        String confirmMessage = confirmationpage.getConfirmationMessage();

        Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
    }

    // Then "Incorrect email or password." message is displayed
    // Error message comes from LandingPage

    @Then("{string} message is displayed")
    public void message_Is_Displayed(String text) {

        // Get actual error message from LandingPage
        String actualMessage = landingPage.getErrorMessage();

        // Compare actual error with expected message from feature file
        Assert.assertEquals(actualMessage, text);
    }

    // Close browser after every Cucumber scenario
    @After
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}