package simpleSeleniumTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SearchbarTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://eventhub.rahulshettyacademy.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//user login
		driver.findElement(By.id("email")).sendKeys("user890@gmail.com");
		driver.findElement(By.id("password")).sendKeys("User@890");
		driver.findElement(By.id("login-btn")).click();
		
		//navigate to evets
		WebElement eventsPage =driver.findElement(By.id("nav-events"));
		Assert.assertTrue(eventsPage.isDisplayed());
		eventsPage.click();
		//searchbar
		WebElement searchItem = driver.findElement(By.cssSelector("input[placeholder*='Search events']"));
		Assert.assertTrue(searchItem.isDisplayed());
		searchItem.sendKeys("dilli",Keys.ENTER);
		
		//Category Filter
		
		Thread.sleep(1000);
		Select category = new Select(driver.findElement(By.cssSelector("div[class='flex flex-col gap-1 sm:w-48'] select:nth-child(1)")));
		category.selectByContainsVisibleText("Concert");
		
		
		Select cityNamee = new Select( driver.findElement(By.cssSelector("div[class='flex flex-col gap-1 sm:w-40'] select:nth-child(1)")));
		cityNamee.selectByVisibleText("Chennai");
		
		//clear all filters
		//driver.findElement(By.xpath("(//button[@type='button'])[1]")).click();

	}

}
