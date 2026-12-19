package manisaiselenium.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import manisaiselenium.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;

	// create constructor to bring life to driver . constructro call first when
	// class is calling
	public LandingPage(WebDriver driver) {
		super(driver);  //giving driver to parent 
		// initialization local variable this. refers to current class variable
		this.driver = driver; // but not coming from standalone test so to bring driver of standalone into
		// landing pages have no idea, no life about driver here bcz driver created in
		// standalone

		// to bring driver into this create object of this Landing page in StandAlone
		// java and send argument of driver there in
		// in obj creation send driver as parameter and catch here in constructor now
		// driver refers to orginal driver
		PageFactory.initElements(driver, this); // uses this current class driver as argument
	}

	// WebElement userEmails = driver.findElement(By.id("userEmail"));

	// pagefactory using this we can reduce syntax of webelement
	@FindBy(id = "userEmail") // at run time it wil change into driver.findElement(By.id("userEmail"
	WebElement userEmail; // and automatically assign into next variable
	// but how this FIndby know about driver -- to know Findby page factort about
	// driver
	// to know driver to find by we have init elements that is used in constructor
	// go and initialize all elements while intilazing to know about driver go to
	// init elements
	// constructor trigger init and giver driver to this current driver
	@FindBy(id = "userPassword")
	WebElement passwordEle;
	@FindBy(id = "login")
	WebElement submit;
	
	//.ng-tns-c4-20.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error.ng-animating
	@FindBy(css="[class*='flyInOut']")
	WebElement erroMessage;   //Webelement so cannot call By  wait for this 

    //create log in funnctional no hardcode -action method 
	public ProductCatalogue loginApplication(String email, String password) {
	    userEmail.sendKeys(email);
	    passwordEle.sendKeys(password);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(submit));

	    try {
	        submit.click();
	    } catch (ElementClickInterceptedException e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
	    }

	    return new ProductCatalogue(driver);
	}
    
    public String getErrorMessage() {
    	waitForWebElementToAppear(erroMessage);
    	return erroMessage.getText();
    	 
    }
    public void goTo() {
    	
    	driver.get("https://rahulshettyacademy.com/client");
    }



}
