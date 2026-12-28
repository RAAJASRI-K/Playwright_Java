package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private final String usernameTextBox="input[name='username']";
	private final String passwordTextBox="input[name='password']";
	private final String loginButton="button[type='submit']";
	private Page page;
	
	public LoginPage(Page page) {
		this.page=page;
	}
	
	public void addUsername(String username) {
		page.fill(usernameTextBox, username);
	}
	
	public void addPassword(String password) {
		page.fill(passwordTextBox, password);
	}
	
	public void clickLoginButton() {
		page.click(loginButton);
	}
	
	

}
