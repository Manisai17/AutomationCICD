package manisaiselenium.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports  getReportObject() {  // static we access directy with out object call

		// ExtentSparkReporter

		String path = System.getProperty("user.dir")
				+ "\\reports\\index.html";

		ExtentSparkReporter reporter =
				new ExtentSparkReporter(path);

		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results Report");

		// ExtentReports - main class

		ExtentReports extent = new ExtentReports();

		extent.attachReporter(reporter);

		extent.setSystemInfo("Tester", "Manisai Godishala");
        // create extent test and store it in path
		extent.createTest(path);   // it will create entry for each test
		//for every test case fo we need to write this ?? no 
		//for this we use testnglisteners -- create  in Testcomponeonts 
		return extent ;// if we return this extentobject here we can use it in listeners 
		
	}
}