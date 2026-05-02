package pageObjects;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PizzaPage {
	WebDriver driver;
	public PizzaPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By reccommendedPizza=By.xpath("//div[contains(@class,'typography-4') and text()='Fiery Schezwan Veggie']");
	private By addBtnOfRecPizza=By.xpath("//div[contains(@class,'typography-4') and text()='Fiery Schezwan Veggie']/parent::a/child::div[@class='mt-auto']/descendant::button/child::span/child::span");
	private By itemInBasket = By.xpath("//div[@data-testid='basket-item-product']");
	private By subTotal=By.xpath("//span[@class='subtotal']");
	private By restHandlingCharges=By.xpath("//div[@class='display-supplement-value']");
	private By totTax=By.xpath("//span[.='Total Tax']/parent::span/following-sibling::span");
	private By totCheckOutPrice=By.xpath("//span[@class='ml-auto text-right']/span[@data-synth='basket-value']");
	private By itemCount=By.xpath("//span[@class='mr-auto text-left']/child::span");
	
	public void addRecPizza() {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(reccommendedPizza));
		driver.findElement(addBtnOfRecPizza).click();
		
		
	}
	
	public boolean validatingItemInBasket() {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement basketItem=wait.until(ExpectedConditions.visibilityOfElementLocated(itemInBasket));
		boolean isItemDisplayedInBasket=basketItem.isDisplayed();
		return isItemDisplayedInBasket;
		
	}
	// following method totalCheckOutPriceValidation() not used in the framework 
	public boolean totalCheckOutPriceValidation() {
		 String subTotPrice=driver.findElement(subTotal).getText();
		 BigDecimal subTotAmt = new BigDecimal(subTotPrice.replaceAll("[^0-9.]", ""));
		 
		 String handlingCharge=driver.findElement(restHandlingCharges).getText();
		 BigDecimal handlingChargeAmt=new BigDecimal(handlingCharge.replaceAll("[^0-9.]", ""));
		 
		 String taxAmount=driver.findElement(totTax).getText();
		 BigDecimal taxAmt=new BigDecimal(taxAmount.replaceAll("[^0-9,.]", ""));
		 
		 String checkOutPrice=driver.findElement(totCheckOutPrice).getText();
		 BigDecimal checkOutAmt=new BigDecimal(checkOutPrice.replaceAll("[^0-9,.]", ""));
		 
		 
		 
		 BigDecimal totalCalculatedSum =subTotAmt.add(handlingChargeAmt).add(taxAmt);
		 if(totalCalculatedSum.compareTo(checkOutAmt)==0)
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
		 
	}
	
	public BigDecimal getSubTotal() {
		String subTotPrice=driver.findElement(subTotal).getText();
		BigDecimal subTotAmt = new BigDecimal(subTotPrice.replaceAll("[^0-9.]", ""));
		return subTotAmt;
	}
	
	public BigDecimal getHnadlingCharges() {
		String handlingCharge=driver.findElement(restHandlingCharges).getText();
		BigDecimal handlingChargeAmt=new BigDecimal(handlingCharge.replaceAll("[^0-9.]", ""));
		return handlingChargeAmt;
	}
	public BigDecimal getTax() {
		String taxAmount=driver.findElement(totTax).getText();
		BigDecimal taxAmt=new BigDecimal(taxAmount.replaceAll("[^0-9,.]", ""));
		return taxAmt;
	}
	
	public BigDecimal getCheckOutPrice() {
		String checkOutPrice=driver.findElement(totCheckOutPrice).getText();
		BigDecimal checkOutAmt=new BigDecimal(checkOutPrice.replaceAll("[^0-9,.]", ""));
		return checkOutAmt;
	}
	
	public BigDecimal calculateExpectedTotal() {
		BigDecimal totalCalculatedSum =getSubTotal().add(getHnadlingCharges()).add(getTax());
		return totalCalculatedSum;
	}
	
	 public boolean verifyPresenceOfItemCount() {
		 boolean status=driver.findElement(itemCount).isDisplayed();
		 return status;
		 
	 }
	 
	 public boolean  verifyCountOfCheckOutPrice() {
		 boolean status=driver.findElement(totCheckOutPrice).isDisplayed();
		 return status;
	 }
	 
	 public void waitUntilCheckoutPriceDisappears() {
		    new WebDriverWait(driver, Duration.ofSeconds(5))
		        .until(ExpectedConditions.invisibilityOfElementLocated(totCheckOutPrice));
		}
	 
	 public boolean isCheckoutPricePresent() {
		 
		 return driver.findElements(totCheckOutPrice).size()>0; 
	 }
}
	 

