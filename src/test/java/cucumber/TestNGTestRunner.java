package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = "src/test/java/cucumber" , glue="manisaiselenium.stepDefinitions",
monochrome=true,tags= "@Regression", plugin= {"html:target/cucumber.html"})

@SuppressWarnings({"removal"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

	// to run cucumber future files teestng provides AbstractCUcumberTest
	

}
