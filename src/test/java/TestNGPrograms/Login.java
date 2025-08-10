package TestNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login{
	
	
	static WebDriver driver;
	
	@BeforeClass
	public static void launch() {
        WebDriverManager.chromedriver().setup(); 
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
	}
		
	@AfterClass
	public static void quitBrowser() {
		
		driver.quit();
	}
	

	@Test
	public void enterValues() {
		
		
		driver.findElement(By.id("email")).sendKeys("deepak@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("deepak@123");
			
	}
	
	@Test(priority = 100)
	public void buttonClick() {
		
		driver.findElement(By.name("login")).click();
		
	}
	
	
		
		
		
		
		
	
}