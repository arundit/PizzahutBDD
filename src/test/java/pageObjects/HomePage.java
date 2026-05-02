package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By location=By.xpath("//input[@type='text']");
	private By firstSuggestedItem=By.xpath("(//button[contains(@class,'suggestion-item')]//div/child::div[@class='typography-4'])[1]");
	
	public boolean userSeeAddressPopUp() {
	
			boolean retPopUp=driver.findElement(location).isDisplayed();
			return retPopUp;
		
	}
	
	public void enterLocation(String loc) {
		driver.findElement(location).sendKeys(loc);
	}
	
	public void selectAddFromFirstOption() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement firstItem=wait.until(ExpectedConditions.visibilityOfElementLocated(firstSuggestedItem));
		firstItem.click();
	}
	
	

}
