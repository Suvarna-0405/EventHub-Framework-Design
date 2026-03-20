package Project.EventHub.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public  LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="email")
	WebElement UserEmail;
	@FindBy(id="password")
	WebElement UserPwd;
	@FindBy(id="login-btn")
	WebElement loginBtn;
	@FindBy(id="logout-btn")
	WebElement logoutbtn;
	
	public HomePage userLogin(String email, String pass ) {
		UserEmail.sendKeys(email);
		UserPwd.sendKeys(pass);
		loginBtn.click();
		return new HomePage(driver);
	}
	
	public void userLogOut() {
		logoutbtn.click();
	}
	

}
