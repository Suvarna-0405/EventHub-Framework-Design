package Project.EventHub.Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchBarPage {
	
WebDriver driver;
	
	public  SearchBarPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "nav-events")
	WebElement eventsPage;
	@FindBy(css = "input[placeholder*='Search events']")
	WebElement searchItem;
	@FindBy(css = "div[class='flex flex-col gap-1 sm:w-48'] select:nth-child(1)")
	WebElement category;
	@FindBy(css = "div[class='flex flex-col gap-1 sm:w-40'] select:nth-child(1)")
	WebElement cityNamee;
	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement clearFilter;
	
	public void navigateToEvents() {
		eventsPage.click();
	}
	
	public void searchBar(String eventname) {
		searchItem.sendKeys(eventname,Keys.ENTER);
	}
	
	public void selectCategory(String categoryName) {
		Select Category = new Select(category);
		Category.selectByContainsVisibleText(categoryName);
	}
	
	public void selectCityName(String cityName) {
		Select CityName = new Select(cityNamee);
		CityName.selectByContainsVisibleText(cityName);
	}
	
	public void clearAllFilter() {
		clearFilter.click();
	}

}
