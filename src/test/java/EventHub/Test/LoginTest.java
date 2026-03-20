package EventHub.Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.LoginPage;

public class LoginTest extends BaseClass{
	
	@Test
	public void loginTest() {
		
		
		LoginPage login = new LoginPage(driver);
		login.userLogin("user890@gmail.com", "User@890");
		

	}

}
