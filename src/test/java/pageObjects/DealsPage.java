package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DealsPage {
	WebDriver driver;

	public DealsPage(WebDriver driver) {
		this.driver = driver;
	}

	private By dealsLabel = By.xpath("//div[contains(@class,'container')]/child::a//span[.='Deals']");
	private By vegetarianToggle=By.xpath("//div[@class='hidden 2xl:flex w-full']/child::div/child::div[@role='button']/child::span[contains(@class,'rounded-full')]");
	private By pizza=By.xpath("//div[contains(@class,'md:flex md:flex-col')]//a/child::span[.='Pizzas']");
	private By drinks=By.xpath("//a[contains(@class,'typography-4')]/child::span[.='Drinks']");
	

	public String dealsPageValidation() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(dealsLabel));

		String currUrl = driver.getCurrentUrl();
		
		return currUrl;
	}
	
	public boolean isVegetarianToggleOff() {
		
		String classValue=driver.findElement(vegetarianToggle).getAttribute("class");
		return classValue.contains("bg-grey-light");
		
		
	}
	
	public void clickOnPizza() {
		driver.findElement(pizza).click();
	}
	
	public void clickDrinksMenu() {
		driver.findElement(drinks).click();
	}

}
