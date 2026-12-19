package manisaiselenium.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import manisaiselenium.pageobjects.CartPage;
import manisaiselenium.pageobjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		// scope of this driver is in this method only and not appear to
		// waitForElementToAppear and other methods
		// now create local variable and assign this driver to local so that all other
		// methods can use this
		this.driver = driver;
		 PageFactory.initElements(driver, this);

	}
      
	@FindBy(css = "button[routerlink*='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(css = "button[routerlink*='myorders']")
	WebElement orderHeader;
	
	// again here we do not know driver life //parent Abstract //child is pom from
	// child to parent driver
	// we know our page objects models has knowledge about driver //by super call

	// public void waitForElementToAppear(By findBy) // findBy comes from pageobject
	// here
//	{
	// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //
	// thisreusable thing
	// wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	// // not webelwebelement
// starts with driver. b // // if it is By we call it By locator return type is by  // here By.

	// }
	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement  findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(findBy));
	}

	public CartPage goToCartPage() {

		cartHeader.click(); // after clicking on cart page in this method if we sure it goes to cartpage
		//create Cartpage obj here and return the object 
		CartPage cartpage=new CartPage(driver);
		return cartpage;
		
	}

	public void waitForElementToDisappear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	public OrderPage goToOrdersPage()
	{
		
		orderHeader.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
		
	}

}
