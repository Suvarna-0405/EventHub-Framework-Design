package EventHub.Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.eventBookingPage;

public class EventBookingTest extends BaseClass{
	
	@Test
	public void eventBooking() {
		eventBookingPage eventBooking = new eventBookingPage(driver);
		eventBooking.customerInfo("User890", "user890@gmail.com", "9876543210");
		eventBooking.viewMyBooking();
	}

}
