package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogOutTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//user login
		driver.findElement(By.id("email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("password")).sendKeys("User@890");
		driver.findElement(By.id("login-btn")).click();
		
		//logout
		WebElement logout =driver.findElement(By.id("logout-btn"));
		logout.click();//redirect to loginPage
		
		System.out.println("User Loggedout succesfully!!");
		
		

	}

}
