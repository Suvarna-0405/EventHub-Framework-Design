package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignUpTest {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//register
		driver.findElement(By.xpath("//a[@href='/register']")).click();
		driver.findElement(By.id("register-email")).sendKeys("");
		driver.findElement(By.id("register-password")).sendKeys("");
		driver.findElement(By.xpath("//input[@placeholder='Repeat your password']")).sendKeys("");
		driver.findElement(By.id("register-btn")).click();
		//user sign-in
		driver.findElement(By.xpath("//a[@href='/login']")).click();
	}	
}
