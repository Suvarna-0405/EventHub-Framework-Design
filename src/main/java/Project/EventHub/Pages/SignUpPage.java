package Project.EventHub.Pages;

import java.util.UUID;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {
WebDriver driver;
	
	public  SignUpPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@href='/register']")
	WebElement registerlink;
	@FindBy(id="register-email")
	WebElement registerEmail;
	@FindBy(id="register-password")
	WebElement password;
	@FindBy(xpath = "//input[@placeholder='Repeat your password']")
	WebElement repeatPass;
	@FindBy(id="register-btn")
	WebElement registerBtn;
	@FindBy(xpath = "//a[@href='/login']")
	WebElement UserLogin;
	
	
	public void UserRegister() {
		registerlink.click();
	}
	
	public HomePage UserDetails() {
		String randomEmail = "User" + UUID.randomUUID().toString().substring(0,5) + "@gmail.com";
		String randomPwd = "Pwd@" + UUID.randomUUID().toString().substring(0, 5);
		registerEmail.sendKeys(randomEmail);
		password.sendKeys(randomPwd);
		repeatPass.sendKeys(randomPwd);
		registerBtn.click();
		
		System.out.println("Signup with Email: " + randomEmail + "|password: " + randomPwd);
		return new HomePage(driver);
	}
	
	public LoginPage userLogin() {
		UserLogin.click();
		return new LoginPage(driver);
	}

}
