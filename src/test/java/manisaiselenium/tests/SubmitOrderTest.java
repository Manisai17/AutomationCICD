package manisaiselenium.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import manisaiselenium.TestComponents.BaseTest;
import manisaiselenium.pageobjects.CartPage;
import manisaiselenium.pageobjects.CheckoutPage;
import manisaiselenium.pageobjects.ConfirmationPage;
import manisaiselenium.pageobjects.LandingPage;
import manisaiselenium.pageobjects.OrderPage;
import manisaiselenium.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName ;

	@Test(dataProvider="getData",groups= {"Purchase"})
	//catching email password product --> but what if we  have more than 5 6 so here we use hashmap 
	//public void submitOrder(String email,String password ,String productName) throws IOException, InterruptedException {
	
	//catching email password product --> but what if we  have more than 5 6 so here we use hashmap 
	public void submitOrder(HashMap<String ,String > input ) throws IOException, InterruptedException { //catching all in hashmap and assigining to input 
     
		// WebDriverManager.chromedriver().setup();
		// WebDriver driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.manage().window().maximize();
		// above 4 lins in basetest
		// no driver here

		// LandingPage landingpage= launchApplication(); --> this is every page starting
		// so generic so using Before methodin basetest so that each test first call
		// this
		// driver.get("https://rahulshettyacademy.com/client"); improvising this in
		// goto()- landingpage --and calling in base test
		// no driver here

		// driver.findElement(By.id("userEmail")).sendKeys("manisai17012002@gmail.com");
		// driver.findElement(By.id("userPassword")).sendKeys("Manisai@17");
		// driver.findElement(By.id("login")).click();
		// now remove above 3 lines of code because it created in landing page
		// LandingPage landingpage = new LandingPage(driver);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //
		// thisreusable thing
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		// landingpage.goTo(); // go to landing page and log in // but now landing page
		// created in Basetest so callling basetest =launch in that goto and retrun
		// landingpage obj and catching that
		// and using it for productcatalogue call
		ProductCatalogue productCatalogue = landingpage.loginApplication(input.get("email"), input.get("password") );
		// ProductCatalogue productCatalogue =new ProductCatalogue(driver); //sending
		// driver from test to pom
		// instead of creating objects individually we know after landing page next
		// prodpage so create obj od prodpom in loginApplication()
		// return productcatalogue object
		List<WebElement> products = productCatalogue.getProductList();

		// WebElement prod = products.stream()
		// .filter(product ->
		// product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
		// .orElse(null); // getProductByNane()
		// prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		// --> addProductToCart()
		// productCatalogue.addProductToCart(productName);
		productCatalogue.addProductToCart(input.get("productName"));

		// driver.findElement(By.cssSelector("button[routerlink*='/dashboard/cart']")).click();
		// =reusable header so created in abstract components in goToCartPage()

		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		// --> ProductCatalogue page -->addToProduct
		// ng-animating for that loading icon we have to wait until it disappears

		// wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		// ---> reusable -abstract waitForElementToDisappear()
		// used in product catalogue in addproducttocart()

		// driver.findElement(By.cssSelector("button[routerlink*='/dashboard/cart']")).click();
		CartPage cartpage = productCatalogue.goToCartPage(); // inheriance child class have access to parent class
																// methods
		// productCatalogue.goToCartPage(); // sure it goes to cartpage next so create
		// cart page obj in this method and retrun cartpage obj instead of creating here
		// obj
		// cartpage pom created for below
		// List<WebElement>
		// cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));

		// Boolean
		// match=cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));

		// CartPage cartpage=new CartPage(driver); no need here because we catched obj
		// from gotocart()
		Boolean match = cartpage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);

		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.Selectcountry("india");
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();
		// driver.findElement(By.cssSelector(".totalRow button")).click();
		// Actions a = new Actions(driver);

		// a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select
		// Country']")), "india").build().perform();
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

		// driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();

		// driver.findElement(By.cssSelector(".action__submit" )).click();

		// String
		// confirmMessage=driver.findElement(By.cssSelector(".hero-primary")).getText();
		String confirmMessage = confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

		Thread.sleep(5000);
		// driver.close(); close driver--> aftermethod in basetest

	}

	
	//Extent Reports
	
	
	
	
	
	
	// To verify ZARA COAT 3 is displaying in oders page
	// Depends on previous test
	@Test(dependsOnMethods={"submitOrder"})  //1st submitOrder run then only this orderhistroy run 
     public void OrderHistory() {   // depends on submit order so run this only when submit order pass 
    	 
    	 ProductCatalogue productCatalogue=landingpage.loginApplication("manisai17012002@gmail.com","Manisai@17");
    	OrderPage orderspage= productCatalogue.goToOrdersPage();
    	// orderspage.VerifyOrderDisplay(productName);
    	Assert.assertTrue(orderspage.VerifyOrderDisplay(productName));
     }
	
	@DataProvider
	public Object[][] getData() throws IOException {	

	List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//manisaiselenium//data//PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)} , {data.get(1)}};   

	}
	 
	//@DataProvider 
	//public Object[][] getData(){
	//	return new Object[][]   {{"manisai17012002@gmail.com" ,"Manisai@17","ZARA COAT 3"}, {"manisaigodishala@gmail.com","Manisai@1","ADIDAS ORIGINAL "}}	
	//}
	

	//@DataProvider 
		//public Object[][] getData(){
	//return new Object[][] {{map} , {map1}};   
   //	HashMap<String ,String> map =new HashMap<String,String>();
//	map.put("email", "manisai17012002@gmail.com");
//	map.put("password", "Manisai@17");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String ,String> map1 =new HashMap<String,String>();
//	map1.put("email", "manisaigodishala@gmail.com");
//	map1.put("password", "Manisai@1");
//	map1.put("productName", "ADIDAS ORIGINAL");
//	//data could be string int anything so generic type all - Onject is created ehere	
//	return new Object[][] {{map} , {map1}};    
//	//catching email password product in main  --> but what if we  have more than 5 6 so here we use hashmap 
//}
	
	
}
