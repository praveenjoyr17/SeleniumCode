package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver  driver;
	private final String url = "https://www.saucedemo.com/";
	
	private By usernameField = By.name("user-name");
	private By passwordField = By.name("password");
	private By LoginBtn = By.id("login-button");
	
	public By errmsg = By.cssSelector("h3[data-test='error']");


public LoginPage(WebDriver driver) {
	
	this.driver = driver;
}

public void navigateTo() {
	if(driver.getCurrentUrl().equals(url)) {
driver.get(url);	}
		
}

public void LoginAction(String username, String password) {
	
	driver.findElement(usernameField).sendKeys(username);
	driver.findElement(passwordField).sendKeys(password);
	driver.findElement(LoginBtn).click();
}

public String errmessag() {
	
	return driver.findElement(errmsg).getText();
}

}