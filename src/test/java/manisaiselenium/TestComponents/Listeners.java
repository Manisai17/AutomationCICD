package manisaiselenium.TestComponents;

import static org.testng.Assert.fail;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;
import org.testng.internal.annotations.IListeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import manisaiselenium.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener { // configure this listeners in pom.xml

	ExtentTest test;

	ExtentReports extent = ExtentReporterNG.getReportObject(); // catching extent object here that we returned in
																// ExtentReporter.getReportObject
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); // thread safe

	@Override
	public void onTestStart(ITestResult result) { // result variable comes from Itestresult holds the information of
													// tescase which is going to execute
		// when any test case for ex- error validation comes to this result catches the
		// test case information so with result we can grab testcasename
		// entry for creating test using Extenttest test and catching testcasename with
		// result and asisigning to 'test' so we can use test in other methods in
		// listeners
		test = extent.createTest(result.getMethod().getMethodName()); // give testcase name here as parameter but how we
		// know testcase name using result
		extentTest.set(test); // assign one unique threadid to test to avoid inconsistency in parallel
								// execution

	}

	@Override
	public void onTestSuccess(ITestResult result) {

		extentTest.get().log(Status.PASS, "Test Passed");
// using test and log status method that logs in extentrepots and passing
		// pass variable so that pass is updated
	}

	@Override
	public void onTestFailure(ITestResult result) {

		// Screenshot takes only when Testfail
		extentTest.get().log(Status.FAIL, "Test Failed");

		// test.fail(result.getThrowable()); // print error message about what error
		// using result variable
		// to avoid thread in consistency to use exactly use object of test use
		// threadextenttest
		extentTest.get().fail(result.getThrowable());
		// Attach screenshot - 2 steps = step 1 takes screenshot step 2 attach
		// screenshot
		// step 1 screenshot taking code is available in basecode to use here we have to
		// extend listeners extending basetest
		// *** how to get driver information from result
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver); // even here we dont know about driver
			// how to get driver for this particualr test case ? we have
			// result == haave data for particular test case
			// result==testcaseinfo===driver and takes screenshot using that particular
			// driver for only that particular test case not for all drivers

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // passing test case name from result // getScreenShot method retunr "path"
			// where screenshot is saved in our local
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName()); // 1 argument asking path of
																						// screenshot //2 argument how

	}

	@Override
	public void onTestSkipped(ITestResult result) {

	}

	// required because TestNG 6.14.3 has no default methods in ITestListener
	// so every method must be written even if empty
	@Override
	public void onStart(ITestContext context) {

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onFinish(ITestContext context) {

		extent.flush(); // not using test.flush here because test is only for one test case
		// here we need to call total report not for one test case so we use
		// extent.flush so that extent refers to whole report not one test case
	}
}
