package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

	public class BaseClass {

	    public static WebDriver driver;
	    
        @BeforeClass
	    public void setUp() {

	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--start-maximized");

	        driver = new ChromeDriver(options);

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://eventhub.rahulshettyacademy.com/login");
	    }

	    
	   @AfterClass 
	   public void tearDown() {
	       if(driver != null) {
	            driver.quit();
	        }
	    }
	}

