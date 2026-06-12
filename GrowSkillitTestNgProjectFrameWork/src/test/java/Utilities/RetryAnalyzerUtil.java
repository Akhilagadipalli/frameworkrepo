package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerUtil implements IRetryAnalyzer {
	
	private int count =0;
	private static final int MaxTry =3;
	
	
	
	public boolean retry(ITestResult result) {
		if(!result.isSuccess()) {
			if(count<MaxTry) {
				count++;
				return true;
			}
		}
		return false;
	}

}
