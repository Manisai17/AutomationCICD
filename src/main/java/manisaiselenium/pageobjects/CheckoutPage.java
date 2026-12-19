package manisaiselenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import manisaiselenium.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent  {
   WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this );
		
	}
	
	private @FindBy(css=".action__submit")
	WebElement submit;
	
	private@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	private	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
			
	//we created actions class 
	
	public void Selectcountry(String countryName) {   //country name comes from testcase
		
		Actions a = new Actions(driver);
				
		a.sendKeys(country, "india").build().perform();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	    waitForElementToAppear(By.cssSelector(".ta-results"));
		//driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	    selectCountry.click();
			
	}
	
	public ConfirmationPage submitOrder() {
		
		//driver.findElement(By.cssSelector(".action__submit" )).click();
		submit.click();
		//after submitting we know it will surely pass to conffirmation page so create confirmationpageobj and return 
	
		return  new ConfirmationPage(driver);
		
	}
	
	
	
}
