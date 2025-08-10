package TestNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProvider1 {

	WebDriver driver;
	@Test(dataProvider = "Login")
	public void launch(String s1,String s2) {
		
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys(s1);
		driver.findElement(By.id("pass")).sendKeys(s2);
		
	
	}
	@DataProvider(name = "Login")
	public Object [][] data(){
		
		return new Object[][] {{"deepak@gmail.com","Deepak@123"},{"balaji@gmail.com","balaji@1965"},
			{"Lakshmidevi@gmail.com","Lakshmi@1971"}};
		
		}
		
		
		
	
}
