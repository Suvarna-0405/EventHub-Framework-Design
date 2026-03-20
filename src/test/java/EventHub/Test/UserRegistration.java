package EventHub.Test;

import org.testng.annotations.Test;

import Base.BaseClass;
import Project.EventHub.Pages.SignUpPage;

public class UserRegistration extends BaseClass{
	
	@Test
	public void signUp() {
		SignUpPage userReg = new SignUpPage(driver);
		userReg.UserRegister();
		userReg.UserDetails();
		
	}
	
	@Test
	public void userLogin() {
		SignUpPage userReg = new SignUpPage(driver);
		userReg.userLogin();
	}

}
