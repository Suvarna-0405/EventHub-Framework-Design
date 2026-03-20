package Project.EventHub.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NavigationPage {
	
WebDriver driver;
	
	public  NavigationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(tagName = "nav")
	WebElement Navbar;
	@FindBy(id = "nav-home")
	WebElement home;
	@FindBy(id = "nav-events")
	WebElement events;
	@FindBy(id = "nav-bookings")
	WebElement MyBookings;
	@FindBy(id = "user-email-display")
	WebElement Userinfo;
	@FindBy(id = "logout-btn")
	WebElement logout;
	
	 // Assertion Methods
    public boolean isNavbarDisplayed() {
        return Navbar.isDisplayed();
    }

    public boolean isHomeDisplayed() {
        return home.isDisplayed();
    }

    public boolean isEventsDisplayed() {
        return events.isDisplayed();
    }
    
    public SearchBarPage navigateToEvents() {
    	events.click();
    	return new SearchBarPage(driver);
   }

    public boolean isMyBookingsDisplayed() {
        return MyBookings.isDisplayed();
    }
    
    public void navigateToMyBookings() {
         MyBookings.click();;
    }

    public boolean isUserInfoDisplayed() {
        return Userinfo.isDisplayed();
    }

    public boolean isLogoutDisplayed() {
        return logout.isDisplayed();
    }

}
