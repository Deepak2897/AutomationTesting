package TestNGPrograms;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HardAssertProgram {
	
    static WebDriver driver;
	@BeforeClass
	public void Launch() {
		
	WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	
	}

	@AfterClass
	public void closeApplication(){
		
		driver.quit();
	}
	
	@Test
	public void details() {
		
		
		Assert.assertTrue(driver.getCurrentUrl().contains("facebook"), "verify url");
		Assert.assertTrue(driver.getTitle().contains("Facebook"), "verify Title");
		
		driver.findElement(By.id("email")).sendKeys("deepak@gmail.com");
		WebElement pw = driver.findElement(By.id("pass"));
		pw.sendKeys("Deepak@123");
		
		Assert.assertEquals(pw.getAttribute("value"), "deepak@123", "verify password");
		
		driver.findElement(By.name("login")).click();
	
	
	
	
	}

}
