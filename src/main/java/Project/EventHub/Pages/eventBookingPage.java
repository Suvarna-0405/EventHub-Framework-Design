package Project.EventHub.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtils;

public class eventBookingPage {
	
WebDriver driver;
WaitUtils wait;
	
	public  eventBookingPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WaitUtils(driver,10);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "customerName")
	WebElement CustomerName;
	@FindBy(id = "customer-email")
	WebElement CustomerEmail;
	@FindBy(id = "phone")
	WebElement phoneNumber;
	@FindBy(id = "confirm-booking")
	WebElement confirmBookingBtn;
	@FindBy(css=".text-xl.font-bold.text-gray-900.mb-1")
	WebElement bookingconfirmMsg;
	
	@FindBy(xpath = "//button[normalize-space()='View My Bookings']")
	WebElement viewMyBookings;
	
	public void customerInfo(String Name, String email, String Number) {
		CustomerName.sendKeys(Name);
		CustomerEmail.sendKeys(email);
		phoneNumber.sendKeys(Number);
		confirmBookingBtn.click();
		
		
	}
	
	public String bookingCofirmation() {
		return wait.waitForElementVisible(bookingconfirmMsg).getText();
	}
	
	public  MyBookingsPage viewMyBooking(){
		viewMyBookings.click();
		return new MyBookingsPage(driver);
	}
	

}
