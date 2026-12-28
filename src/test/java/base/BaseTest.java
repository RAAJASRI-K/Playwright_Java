package base;

import java.lang.reflect.Method;

//import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeMethod //runs before every testNG methods that is @Test //provided by TestNG framework
	public void setUp(Method method) { //Method is a class provided by java
		
		extent=ExtentManager.getInstance();
		test=extent.createTest(method.getName());// .getName() returns the name of the currently executing test method as a String.
		//createTest() is a method provided by the ExtentReports library.Itcreates a new test entry inside the report.
		playwright=Playwright.create();
		browser=playwright.chromium().launch(new BrowserType.LaunchOptions().
				setHeadless(false).setSlowMo(1000));// slows down the automation actions by 1 sec for observing
		page=browser.newPage();	
		page.setDefaultTimeout(30000);
	}
	
	@AfterMethod //runs after every testNG methods that is @Test //provided by TestNG framework
	public void tearDown(ITestResult result) { //ITestResult is the class provided by TestNG framework. It stores information about the execution result of a test method.
		
		if(result.getStatus()==ITestResult.FAILURE) {
			test.fail(result.getThrowable());//retrieves the failure info
			
			String screenshotPath=ScreenshotUtil.takeScreenshot(page,result.getName());//test-output/screenshots/test_20261228.png
			String projectPath=System.getProperty("user.dir");//C:/Users/raaja/eclipse-workspace/PlaywrightProject
			String absoluteScreenPath=projectPath+"/"+screenshotPath;// C:/Users/raaja/eclipse-workspace/PlaywrightProject/test-output/screenshots/test_20261228.png
			test.addScreenCaptureFromPath(absoluteScreenPath, "screenshot");//Attaching the screenshot to ExtentReports
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}else {
			test.skip("Test Skipped");
		}
		extent.flush();
		if(browser!=null) browser.close();//If a Browser object exists, close it. Otherwise, skip this statement.
		if(playwright!=null) playwright.close();//This checks whether the Playwright object has been initialized.
	}
}
