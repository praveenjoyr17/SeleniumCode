import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class LoadDriver {

	WebDriver driver;
	public ExtentSparkReporter htmlReporter;
	static ExtentReports extent;
	static ExtentTest test;


	
	@BeforeClass()
	public void extentReportSetup() {
		//location of the extent report
		htmlReporter = new ExtentSparkReporter("C:\\Users\\Praveen Joy\\eclipse-workspace\\SeleniumJava\\test-output\\ExtentReport.html");		
		extent = new ExtentReports();  //create object of ExtentReports
		extent.createTest("LoadDriver");
	    
	htmlReporter.config().setTheme(Theme.DARK);
		
		extent.attachReporter(htmlReporter);
		
	}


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
    
   
    @AfterClass()
    public static void endTest()
    {
    	
    	extent.flush();
    }
    }
