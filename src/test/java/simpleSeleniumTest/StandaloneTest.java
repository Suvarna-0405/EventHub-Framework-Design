package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StandaloneTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//user login
		driver.findElement(By.id("email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("password")).sendKeys("User@890");
		driver.findElement(By.id("login-btn")).click();
		
		//view all events
		driver.findElement(By.xpath("//a[text()='View all →']")).click();
		//select the event
		driver.findElement(By.xpath("(//a[@id='book-now-btn'])[2]")).click();
		
		//button[@type='button']- ticket count
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		
		//User details
		driver.findElement(By.id("customerName")).sendKeys("User890");
		driver.findElement(By.id("customer-email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9874563210");
		driver.findElement(By.id("confirm-booking")).click();
		
		WebElement bookingconfirmMsg =driver.findElement(By.cssSelector(".text-xl.font-bold.text-gray-900.mb-1"));
		System.out.println("Confirmation Message: " + bookingconfirmMsg.getText());
		
		//view my bookings
		driver.findElement(By.xpath("//button[normalize-space()='View My Bookings']")).click();
		
		
		//cancel the ticket
		driver.findElement(By.id("cancel-booking-btn")).click();
		//id=confirm-dialog-yes
		driver.findElement(By.id("confirm-dialog-yes")).click();
		
		//Booking cancelled successfully

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement confirmMsg = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//*[contains(text(),'Booking cancelled successfully')]")
		        ));

		System.out.println("Confirmation Message: " + confirmMsg.getText());
		
	}

}
