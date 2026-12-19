package manisaiselenium.pageobjects;
import manisaiselenium.AbstractComponents.AbstractComponent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import manisaiselenium.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	// create constructor to bring life to driver . constructro call first when
	// class is calling
	public ProductCatalogue(WebDriver driver) {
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

	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	// pagefactory using this we can reduce syntax of webelement
	@FindBy(css = ".mb-3") // at run time it wil change into driver.findElement(By.id("userEmail"
	List<WebElement> products; // and automatically assign into next variable
	// but how this FIndby know about driver -- to know Findby page factort about
	// driver
	// to know driver to find by we have init elements that is used in constructor
	// go and initialize all elements while intilazing to know about driver go to
	// init elements
	// constructor trigger init and giver driver to this current driver
	//@FindBy(css=".ng-animating")
	//WebElement spinner;
	By spinner = By.cssSelector(".ng-animating");
	
	By productsBy=By.cssSelector(".mb-3");   // it is By. so no page object used here so no FIndby
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toastMessage =By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList() {
		
		//if we want products first we have to wait for products to appear 
		waitForElementToAppear(productsBy);
		return products;
	}
	

	public WebElement getProductByName(String productName) {
		
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) throws InterruptedException {  //product name we get from test 
		
		WebElement prod =getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);

		
	}
	

    



}
