package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest{
//	@Test
//	public void test() {
//		LoginPage loginpage=new LoginPage(page);
//		HomePage homepage=new HomePage(page);
//		
//		System.out.println("Step 1: Navigating");
//		test.info("Navigating to login page");
//		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
//		System.out.println("Step 2: Adding username");
//		test.info("Adding username");
//		loginpage.addUsername("Admin");
//		
//		System.out.println("Step 3: Adding password");
//		test.info("Adding password");
//		loginpage.addPassword("admin123");
//		
//		 System.out.println("Step 4: Clicking login");
//		test.info("checking homepage");
//		loginpage.clickLoginButton();
//		
//		homepage.clickTimeLink();
//		
//		test.info("All steps completed");
//		
//		
//	}
	@Test
	public void test1() {
		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
		
		
	}
	@Test
	public void test2() {
		LoginPage loginpage=new LoginPage(page);
//		HomePage homepage=new HomePage(page);
		
		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding username");
		loginpage.addUsername("Admin");
		
		test.info("Adding password");
		loginpage.addPassword("admin123");
		
		test.info("checking homepage");
		loginpage.clickLoginButton();
		
//		homepage.clickTimeLink();
		
		test.info("All steps completed");	
		
	}

}
