package Project.EventHub;

import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.LoginPage;
import Project.EventHub.Pages.NavigationPage;
import Project.EventHub.Pages.SearchBarPage;

public class VerificationOfSerchTab extends BaseClass{
	
	@Test
	public void  setUpTest(){
		
		LoginPage login = new LoginPage(driver);
		login.userLogin("user890@gmail.com", "User@890");
	}
	
	@Test
	public void virifySearchTab() {
		NavigationPage nav = new NavigationPage(driver);
		SearchBarPage searchTab = nav.navigateToEvents();
		searchTab.navigateToEvents();
		searchTab.searchBar("dilli");
		searchTab.selectCategory("Concert");
		searchTab.selectCityName("Chennai");
		searchTab.clearAllFilter();
	}

}
