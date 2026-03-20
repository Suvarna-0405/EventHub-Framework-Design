package Project.EventHub.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
WebDriver driver;
	
	public  HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text()='View all →']")
	WebElement viewAll;
	@FindBy(xpath = "(//a[@id='book-now-btn'])[2]")
	WebElement eventName;
	
	public eventBookingPage eventsCatalog() {
		viewAll.click();
		eventName.click();
		return new eventBookingPage(driver);
	}

}
