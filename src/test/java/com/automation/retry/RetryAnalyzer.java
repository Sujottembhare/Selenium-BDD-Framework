package com.automation.retry;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
public class RetryAnalyzer implements IRetryAnalyzer {
	private int retryCount = 0;
	private int maxRetryCount = 2;
	@Override
	public boolean retry(ITestResult result) {

		if (retryCount < maxRetryCount) {
		    retryCount++;
		    return true;
		}

		return false;   
	}
	
}

//ITestResult contains information about the test execution.
//true means retry the test.
//false means don't retry.
