package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtils {
	

    WebDriver driver;
    Actions action;
    JavascriptExecutor js;

    // Constructor
    public ActionsUtils(WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    // Scroll to element using Actions
    public void scrollToElement(WebElement element) {
        action.scrollToElement(element).perform();
    }

    // Hover over element
    public void hoverOverElement(WebElement element) {
        action.moveToElement(element).build().perform();
    }

    // Drag and Drop
    public void dragAndDrop(WebElement source, WebElement target) {
        action.dragAndDrop(source, target).build().perform();
    }

    // Click using Actions
    public void clickElement(WebElement element) {
        action.moveToElement(element).click().build().perform();
    }

    // JS Scroll into view (optional)
   
    public void jsScrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
}


