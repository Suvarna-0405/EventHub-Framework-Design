package Utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	 WebDriver driver;
	 WebDriverWait wait;
	
		
		// Constructor
	    public WaitUtils(WebDriver driver, int timeoutInSeconds) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    }

	    // Wait for element to be visible
	    public WebElement waitForElementVisible(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Wait for element to be clickable
	    public WebElement waitForElementClickable(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    // Wait for element to be present using By locator
	    public WebElement waitForElementPresent(By locator) {
	        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	    }

	    // Wait for text to be present in element
	    public boolean waitForTextPresent(String text, WebElement element) {
	        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	    }

	    // Wait for alert to be present
	    public void waitForAlert() {
	        wait.until(ExpectedConditions.alertIsPresent());
	    }


		

}
