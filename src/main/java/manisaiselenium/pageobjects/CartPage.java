package manisaiselenium.pageobjects;

import manisaiselenium.AbstractComponents.AbstractComponent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import manisaiselenium.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	@FindBy(css = ".totalRow button")
	WebElement checkoutEle;

	@FindBy(css = ".cartSection h3")
	private List<WebElement> cartproducts;

	// create constructor to bring life to driver . constructro call first when
	// class is calling
	public CartPage(WebDriver driver) {
		super(driver); // super call in every child to give driver to parent abstract component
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

	public Boolean VerifyProductDisplay(String productName) {

		Boolean match = cartproducts.stream()
				.anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productName));
		return match;

	}

	public  CheckoutPage goToCheckout() {
        
		checkoutEle.click();
		return new CheckoutPage(driver);
	}

}
