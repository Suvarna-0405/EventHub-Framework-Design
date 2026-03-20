package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NaviagationBarTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//user login
		driver.findElement(By.id("email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("password")).sendKeys("User@890");
		driver.findElement(By.id("login-btn")).click();
		
		//nav bar
		WebElement navbar = driver.findElement(By.tagName("nav"));
		Assert.assertTrue(navbar.isDisplayed());
		
		WebElement home =driver.findElement(By.id("nav-home"));
		WebElement events =driver.findElement(By.id("nav-events"));
		WebElement MyBookings =driver.findElement(By.id("nav-bookings"));
		WebElement User =driver.findElement(By.id("user-email-display"));
		WebElement logout =driver.findElement(By.id("logout-btn"));
		
		Assert.assertTrue(home.isDisplayed());
		Assert.assertTrue(events.isDisplayed());
		Assert.assertTrue(MyBookings.isDisplayed());
		Assert.assertTrue(User.isDisplayed());
		Assert.assertTrue(logout.isDisplayed());
		
		System.out.println("Test passed successfully");

	}

}
