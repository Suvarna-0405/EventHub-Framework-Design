package Project.EventHub;

import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseClass;
import Project.EventHub.Pages.HomePage;
import Project.EventHub.Pages.LoginPage;
import Project.EventHub.Pages.MyBookingsPage;
import Project.EventHub.Pages.NavigationPage;

public class ViewMyBookings extends BaseClass{
	
	
	@Test
	public void setupTest() {
		LoginPage login = new LoginPage(driver);
		HomePage home =login.userLogin("user890@gmail.com", "User@890");
		NavigationPage nav = new NavigationPage(driver);
		nav.navigateToMyBookings();
			
	}	
	
	@Test
	public void verifyTicketDetailsAndRefund() {
		MyBookingsPage bookingsPage = new MyBookingsPage(driver);
		boolean bookingPage =bookingsPage.viewTicketDetails();
		Assert.assertTrue(bookingPage);
		bookingsPage.refund();
		String refundResult= bookingsPage.getrefundConfirmation();
		Assert.assertEquals("Eligible for refund. Single-ticket bookings qualify for a full refund.", refundResult);
		bookingsPage.ticketBookingDetails();
		bookingsPage.cancellingBooking();
		bookingsPage.backToMyBookingsPage();
		bookingsPage.clearAllBookings();
		
	}

}
