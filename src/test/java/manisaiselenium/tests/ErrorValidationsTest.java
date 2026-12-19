package manisaiselenium.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import manisaiselenium.TestComponents.BaseTest;
import manisaiselenium.TestComponents.Retry;
import manisaiselenium.pageobjects.CartPage;
import manisaiselenium.pageobjects.CheckoutPage;
import manisaiselenium.pageobjects.ConfirmationPage;
import manisaiselenium.pageobjects.LandingPage;
import manisaiselenium.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
   
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() {

		String productName="ZARA COAT 3";
		landingpage.loginApplication("manisaigoud9@gmail.com", "Arjun4");
		//landingpage.getErrorMessage();
		
		Assert.assertEquals("Incorrect email  password.", landingpage.getErrorMessage());
		
		
	}
	

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
	String productName="ZARA COAT 3";

	//WebDriverManager.chromedriver().setup();
	
	ProductCatalogue productCatalogue=landingpage.loginApplication("manisaigodishala@gmail.com","Manisai@1");
	List<WebElement> products =productCatalogue.getProductList();
	productCatalogue.addProductToCart(productName);
    CartPage cartpage= productCatalogue.goToCartPage();
    
    Boolean match=cartpage.VerifyProductDisplay("ZARA COAT 33");
    Assert.assertFalse(match);

	
}
	

}
