package com.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.FeatureWrapper;
import org.testng.annotations.Test;
import com.automation.retry.RetryAnalyzer;
import org.testng.annotations.DataProvider;
import org.testng.ITestContext;


@CucumberOptions(
	features ="src/test/resources/features",     //Location of .feature files
	glue ="com.automation",              //Location of package containing step definitions and hooks
	plugin= {"pretty","html:target/cucumber-reports.html","json:target/cucumber.json"}, //	Controls test execution output
	monochrome = true  //Display the console output in a proper readable format
		)

public class TestRunner extends AbstractTestNGCucumberTests {
	@Test(
		    dataProvider = "scenarios",
		    retryAnalyzer = RetryAnalyzer.class
		)
		@Override
		public void runScenario(
		        PickleWrapper pickleWrapper,
		        FeatureWrapper featureWrapper) {

		    super.runScenario(pickleWrapper, featureWrapper);
		}
	

@Override
@DataProvider(parallel = true)
public Object[][] scenarios(ITestContext context) {
    return super.scenarios(context);
}


}
