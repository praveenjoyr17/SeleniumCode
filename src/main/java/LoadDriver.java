import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoadDriver {

	WebDriver driver;
	
    @BeforeTest
	public void setup() {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Praveen Joy\\Documents\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		String title = driver.getTitle();
		System.out.println(title);
		
		
	}
	
    @Test
	public void LoginTest() 
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		driver.findElement(By.id("login-button")).click();;

	}
	
    
    @AfterTest
    public void AddtoCart()  
	{
    	
    	WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	
    	WebElement sbtm = wait.until( ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack")));

    	sbtm.click();
    	
		driver.findElement(By.xpath("//a[contains(@class,'shopping_cart_link') and contains(@aria-label,'Cart, 1 items')]")).click();;

    
	}
    
    @AfterTest
    public void Checkout()
	{
    	
    	
		/*
		 * Actions actions = new Actions(driver);
		 * 
		 * 
		 * WebElement element = driver.findElement(By.linkText("Ok"));
		 * 
		 * actions.moveToElement(element).click().build().perform();
		 */
   
    	
    	
	}
	
    
    
    
    
    
}
