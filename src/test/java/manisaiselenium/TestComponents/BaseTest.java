package manisaiselenium.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import manisaiselenium.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver; // here webdriver have no life unlike POM we get if from testcase or somewhere
								// but here no life for driver
								// giving life to this driver from listenersclass
	public LandingPage landingpage; // calling here because we removed launch in submit order
	// so no scope for landingobj there in submitoder and no productcatalogue obj so
	// if we call here public varaible
	// Beforemethod launchapplication -->initialize driver give dirver goto give
	// landingpage and that landingpageobj assign to global varaiable here
	// landingpageobj
	// and submit order extends BaseTest so landingobj call directly no scope
	// problem

	public WebDriver initializeDriver() throws IOException {

	    // but for other browsers we use propertiies class that uses our property file
	    // decide what browser and what testcase we have to call //create resources
	    // packafe --global datafile
	    // create using .properties extension in GlobalData so that propertu class will
	    // use heree

	    Properties prop = new Properties();

	    FileInputStream fis = new FileInputStream(
	            System.getProperty("user.dir")
	            + "\\src\\main\\java\\manisaiselenium\\resources\\GlobalData.properties");

	    prop.load(fis); // it will take only inpit stream so to convert globaldata into filestream
	    fis.close();

	    String browserName = System.getProperty("browser") != null
	            ? System.getProperty("browser")
	            : prop.getProperty("browser");

	    // to seend from maven cmd

	    // String browserName = prop.getProperty("browser"); // send from global data
	    // but to send from cmd maven ?

	    // chrome
	    if (browserName.contains("chrome")) {

	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--remote-allow-origins=*");

	        // if browser name contains headless then browser will run without UI
	        if (browserName.contains("headless")) {

	            options.addArguments("--headless=new");
	            options.addArguments("--window-size=1920,1080");
	        }

	        WebDriverManager.chromedriver().setup();

	        driver = new ChromeDriver(options);

	        // setting browser window size
	        // this is useful for consistent execution
	        driver.manage().window().setSize(new Dimension(1440, 900));

	        if (!browserName.contains("headless")) {
	            driver.manage().window().maximize();
	        }

	    } else if (browserName.equalsIgnoreCase("firefox")) {

	        WebDriverManager.firefoxdriver().setup();
	        driver = new FirefoxDriver();
	        driver.manage().window().maximize();

	    } else if (browserName.equalsIgnoreCase("edge")) {

	        WebDriverManager.edgedriver().setup();
	        driver = new EdgeDriver();
	        driver.manage().window().maximize();

	    } else {

	        throw new IllegalArgumentException(
	                "Unsupported browser: " + browserName);
	    }

	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	    return driver;
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {

		// read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		// import jackson from maven org
		// String to HashMap-jackson Databind

		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data; // {map,map}
	}

	// sending testcasename from our test - listeners when test fail this execute
	// and testcase name comes from result.getMethod.getMethoddName()
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException { // no life for driver here
																							// and in basetest also no
																							// driver life so send as
																							// argument here and call in
																							// listenrs in what way
																							// driver gets life
		// 1 parameter testcasename fromlistener and driver from listener == in listener
		// we have result== result have testdata==testdata have driver info
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file); // taking file objects as parameters not stringo file path -->(File srcFile ,
											// File Destfile)Fileobjects here

		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
//this method taking screenshot and returning us the path where screenshot is stored
	}

	// launch in base class because this is first strp for all test cases
	@BeforeMethod(alwaysRun = true) // automatically call first
	// always run=true no matter what test suites groups run is called this methods
	// will run and no failure
	public LandingPage launchApplication() throws IOException {
		// launch first
		driver = initializeDriver(); // initializing here to open browser and catch webdriver and calling launch in
										// submitorder
		// here we use landing page
		landingpage = new LandingPage(driver); // assiginig one driver to each testcase before running method execute
												// and that driver goes to listeners == stores in result
		// here driver previously we got from submitorder test case but now how ?
		// because no web driver in submit test now
		// that is why we calling here initializeDriver() that is returning webdriver
		// catching that webdriver and calling here in landingpage(dirver) and calling
		// go to
		// in goto we have url call
		landingpage.goTo();
		return landingpage; // return here to catch in submitorder test while calling launchApplication and
							// catching landingpage obj and using it for productcatalogue call

	}

	@AfterMethod(alwaysRun = true) // without always run true groups test may fail because they only run grouptests
									// and aftermethod beforemethod conflict will raise here
	// always run=true no matter what test suites groups run is called this methods
	// will run and no failure //automatically call last
	public void tearDown() {

	    if (driver != null) {
	        driver.close();
	    }

	}

}
