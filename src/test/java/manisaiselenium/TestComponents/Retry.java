package manisaiselenium.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

	int count=0;
	int maxTry=1;   // run up to 1 time 
	@Override
	public boolean retry(ITestResult result) {   // only run if method return true 
		// TODO Auto-generated method stub
		
		if(count<maxTry) {
			
			count++;
			return true;
		}
		
		return false ;
		
	}

	
	
}
