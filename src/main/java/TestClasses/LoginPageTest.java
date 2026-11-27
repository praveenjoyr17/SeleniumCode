package TestClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.LoginPage;
import junit.framework.Assert;

public class LoginPageTest {

	private WebDriver driver;
	private LoginPage loginpage ;
	
	@BeforeMethod
	public void setup() {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Praveen Joy\\Documents\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		loginpage = new LoginPage(driver);
	}
	
	@Test
	public void ValidLogin() {
		
		loginpage.navigateTo();
		loginpage.LoginAction("abs", "jds");
		
		String expectedurl ="https://www.saucedemo.com/";
		
		//Assert.assertEquals(driver.getCurrentUrl(), expectedurl);
	}
	
	@Test
	public void InvalidUrl() {
		
		loginpage.navigateTo();
		loginpage.LoginAction("invslaid", "wrong");
		
		String errMessage = "Epic sadface: Username and password do not match any user in this service";
				
				Assert.assertEquals(loginpage.errmsg,errMessage);
	}
}
