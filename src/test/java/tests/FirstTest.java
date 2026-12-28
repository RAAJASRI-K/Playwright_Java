package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {
	
	@Test //provided by TestNG framework
	public void verifyTitle() {
		page.navigate("https://google.com/ncr");
		if(page.isVisible("button:has-text('Accept all')")) {// locator searches for a button containing the text Accept all.
			page.click("button:has-text('Accept all')");
		}
		System.out.println("The Page Title is : "+page.title());
	}
	public static void main(String[] args) {
		Playwright pr=Playwright.create();
		Browser br=pr.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page p=br.newPage();
		p.navigate("https://google.com");
		System.out.println(p.title());
		br.close();
	}
}
