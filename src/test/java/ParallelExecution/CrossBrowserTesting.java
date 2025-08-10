package ParallelExecution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;

public class CrossBrowserTesting {

	WebDriver driver;

	@Parameters({"browsername"})
	@Test
	public void Launch(String browsername) {
	

    if (browsername.equals("Chromee")) {
    	
    	WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
	}else if (browsername.equals("Firefoxx")) {
		
		WebDriverManager.firefoxdriver().setup();
	    driver = new FirefoxDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.facebook.com/");
		
	}else if (browsername.contains("Ie")) {
		
		WebDriverManager.iedriver().setup();
	    driver = new InternetExplorerDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.facebook.com/");
	}
	
	else {
		System.out.println("Invalid browser");
	}
    
	}
	
}
	
	
	
	
	
	

