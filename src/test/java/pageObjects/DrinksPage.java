package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DrinksPage { 
	WebDriver driver;
	public DrinksPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By pepsiAddBtn=By.xpath("//button[@data-synth='button--pepsi-600ml--one-tap']");
	private By itemCount=By.xpath("//span[@class='mr-auto text-left']/child::span");
	private By removeButton=By.xpath("//a[contains(@class,'basket-item-product-edit')]/parent::div/child::button[contains(@data-synth,'basket-item-remove--')]");
	private By checkOutButton=By.xpath("//span[text()='Checkout']");
	private By minDeliverySpendPopUp=By.xpath("//h3[contains(@class,'typography-2')]/child::span");
	
	
	public void clcikOnPepsi() {
		driver.findElement(pepsiAddBtn).click();
	}
	
	public int validatingMultipleItemInCheckOut() {
		String itemCnt=driver.findElement(itemCount).getText();
		int count=Integer.parseInt(itemCnt.replaceAll("[^0-9]",""));
		return count;
	}
	
	public void clickingRemoveButton() {
		driver.findElement(removeButton).click();
	}
	
	public void clickingOnCheckOut() {
		driver.findElement(checkOutButton).click();
	}
	
	public String fetchMinDeliverySpendText() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement popUpText=wait.until(ExpectedConditions.visibilityOfElementLocated(minDeliverySpendPopUp));
		String notifyMessage=popUpText.getText();
		return notifyMessage;
	}

}
