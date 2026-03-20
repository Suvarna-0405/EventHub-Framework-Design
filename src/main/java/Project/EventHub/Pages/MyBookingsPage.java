package Project.EventHub.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.ActionsUtils;
import Utilities.WaitUtils;

public class MyBookingsPage {
	
WebDriver driver;
WaitUtils wait;
ActionsUtils action;
JavascriptExecutor js;
	
	public  MyBookingsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WaitUtils(driver,10);
		this.action = new ActionsUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "cancel-booking-btn")
	WebElement CancelTicket;
	@FindBy(id = "confirm-dialog-yes")
	WebElement CancelTicketConfirm;
	@FindBy(xpath = "//*[contains(text(),'Booking cancelled successfully')]")
	WebElement confirmMsg;
	
	//view details of ticket
	
	@FindBy(xpath = "(//button[contains(text(),'View Details')])[1]")
	WebElement viewDetails;
	@FindBy(id = "check-refund-btn")
	WebElement refund;
	@FindBy(id = "refund-result")
	WebElement refundcofrim;
	@FindBy(xpath = "(//div[@class='space-y-3'])[4]")
	WebElement TicketInfo;
	@FindBy(xpath = "//button[text()='Cancel Booking']")
	WebElement bookingcancel;
	@FindBy(xpath = "//button[text()='Cancel']")
	WebElement rejectbookingcancel;
	
	
	//back to bookingPage
	@FindBy(xpath = "//button[text()='← Back to My Bookings']")
	WebElement bookingPage;
	//clear all bookings
	@FindBy(xpath = "//button[text()='Clear all bookings']")
	WebElement clearAllBookings;
	
	
	public void ticketCancellation() {
		CancelTicket.click();
		CancelTicketConfirm.click();
		
	}
	
	public String bookingCancelMsg() {
		return wait.waitForElementVisible(confirmMsg).getText();
	}
	
	public boolean viewTicketDetails() {
		viewDetails.click();
		return true;
	}
	
	public void refund() {
		
		//action.scrollToElement(refund);
		action.scrollToElement(refund);
		wait.waitForElementVisible(refund);
		refund.click();
		
	}
	
	public String getrefundConfirmation() {
		wait.waitForElementVisible(refundcofrim);
		 return refundcofrim.getText();
	
	}
	
	public void ticketBookingDetails() {
		action.scrollToElement(TicketInfo);
		String BookingDetails = TicketInfo.getText();
		System.out.print(BookingDetails);
	}
	
	public void cancellingBooking() {
		action.scrollToElement(bookingcancel);
		bookingcancel.click();
		rejectbookingcancel.click();
	}
	
	public void backToMyBookingsPage() {
		action.scrollToElement(bookingPage);
		bookingPage.click();
	}
	
	public void clearAllBookings() {
		clearAllBookings.click();
		driver.switchTo().alert().dismiss();
	}

}








