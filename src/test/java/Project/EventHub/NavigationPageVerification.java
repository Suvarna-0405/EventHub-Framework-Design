package Project.EventHub;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.LoginPage;
import Project.EventHub.Pages.NavigationPage;

public class NavigationPageVerification extends BaseClass{
	
	@Test
	public void VerifyNavigationBar() {
		
		LoginPage login = new LoginPage(driver);
		login.userLogin("user890@gmail.com", "User@890");
		
		NavigationPage nav = new NavigationPage(driver);
		// Assertions
        Assert.assertTrue(nav.isNavbarDisplayed(), "Navbar should be displayed");
        Assert.assertTrue(nav.isHomeDisplayed(), "Home button should be displayed");
        Assert.assertTrue(nav.isEventsDisplayed(), "Events button should be displayed");
        Assert.assertTrue(nav.isMyBookingsDisplayed(), "MyBookings button should be displayed");
        Assert.assertTrue(nav.isUserInfoDisplayed(), "User info should be displayed");
        Assert.assertTrue(nav.isLogoutDisplayed(), "Logout button should be displayed");
	}

}
