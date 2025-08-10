package TestNGPrograms;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assert1 {
	
static WebDriver driver;
	
	@BeforeClass
	public void launch() {
		
        WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
	}
		
	@AfterClass
	public void quitBrowser() {
		
		driver.quit();
	}
	
	@Test
	public void enterValues() {
		
		String url = driver.getCurrentUrl();
		boolean  b = url.contains("facebook");
		Assert.assertTrue(b);
		driver.findElement(By.id("email")).sendKeys("deepak@gmail.com");
		WebElement pw =  driver.findElement(By.id("pass"));
		pw.sendKeys("deepak@123");
	    String pwvalue = pw.getAttribute("value");
        Assert.assertEquals(pwvalue, "Deepak@123"); 
			
	}

}
