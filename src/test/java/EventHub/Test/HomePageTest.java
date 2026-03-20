package EventHub.Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.HomePage;

public class HomePageTest extends BaseClass{
	
	@Test
	public void homePageTest() {
		HomePage home = new HomePage(driver);
		home.eventsCatalog();
		
	}

}
