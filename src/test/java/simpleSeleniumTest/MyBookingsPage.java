package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class MyBookingsPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//user login
		driver.findElement(By.id("email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("password")).sendKeys("User@890");
		driver.findElement(By.id("login-btn")).click();
		
		//navigate to MyBookings
		WebElement MyBookings =driver.findElement(By.id("nav-bookings"));
		Assert.assertTrue(MyBookings.isDisplayed());
		MyBookings.click();
		
		//view details of ticket
		WebElement viewDetails = driver.findElement(By.xpath("(//button[contains(text(),'View Details')])[1]"));
		viewDetails.click();
		Assert.assertTrue(viewDetails.isDisplayed());
		
		//refund
		Actions action = new Actions(driver);
		
		WebElement refund =driver.findElement(By.id("check-refund-btn"));
		action.scrollToElement(refund).build().perform();
		wait.until(ExpectedConditions.visibilityOf(refund));
		refund.click();
		
		WebElement refundcofrim =driver.findElement(By.id("refund-result"));
		wait.until(ExpectedConditions.visibilityOf(refundcofrim));
		String refundResult = refundcofrim.getText();
		Assert.assertEquals("Eligible for refund. Single-ticket bookings qualify for a full refund.", refundResult);
		
		//get the ticket booking details
		WebElement TicketInfo =  driver.findElement(By.xpath("(//div[@class='space-y-3'])[4]"));
		action.scrollToElement(TicketInfo).build().perform();
		String BookingDetails = TicketInfo.getText();
		System.out.print(BookingDetails);
		
		//back to booking page
		WebElement bookingPage =driver.findElement(By.xpath("//button[text()='← Back to My Bookings']"));
		action.scrollToElement(bookingPage).build().perform();
		bookingPage.click();
		Assert.assertTrue(MyBookings.isDisplayed());
		
		
		//bookings cancel button
		WebElement bookingcancel =driver.findElement(By.xpath("//button[text()='Cancel Booking']"));
		action.scrollToElement(bookingcancel).build().perform();
		bookingcancel.click();
		driver.findElement(By.xpath("//button[text()='Cancel']")).click();
		
		//clear all bookings
		driver.findElement(By.xpath("//button[text()='Clear all bookings']")).click();
		driver.switchTo().alert().dismiss();
		
		System.out.println(" "+"Test passed");
		

	}

}
