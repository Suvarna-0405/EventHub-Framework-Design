package Project.EventHub;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.HomePage;
import Project.EventHub.Pages.LoginPage;
import Project.EventHub.Pages.MyBookingsPage;
import Project.EventHub.Pages.eventBookingPage;

public class E2ETesting extends BaseClass{
	
	@Test
	public void e2eTesting() {
		
		LoginPage login = new LoginPage(driver);
		HomePage home =login.userLogin("user890@gmail.com", "User@890"); 
		eventBookingPage eventPage =home.eventsCatalog();
		eventPage.customerInfo("User", "user890@gmail.com", "9874563210");
		
		String msg = eventPage.bookingCofirmation();
		Assert.assertEquals("Booking Confirmed! 🎉", msg);
		
		MyBookingsPage bookingsPage = eventPage.viewMyBooking();
		bookingsPage.ticketCancellation();  
		String Msg = bookingsPage.bookingCancelMsg();
		Assert.assertEquals(Msg, "Booking cancelled successfully");
		
		
	}

}
