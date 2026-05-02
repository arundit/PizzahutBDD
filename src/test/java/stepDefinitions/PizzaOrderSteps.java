package stepDefinitions;

import io.cucumber.java.en.*;
import pageObjects.DealsPage;
import pageObjects.DrinksPage;
import pageObjects.HomePage;
import pageObjects.PizzaPage;
import testBase.BaseClass;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.math.BigDecimal;



public class PizzaOrderSteps extends BaseClass{
	
	HomePage hp;
	DealsPage dp;
	PizzaPage pp;
	DrinksPage drp;
	BigDecimal initialPrice;
	
	@Given("User launch Pizzahut application with {string}")
	public void launchApp(String url) {
	    driver.get(url);
	    log.info("user launched application sucessfully");
	  
	}

	@When("User wait for auto location black pop up screen")
	public void waitForLocationPopup() {
		log.info("Pop-up is handled via ChromeOptions in BaseClass.");
	}

	@Then("User close the pop up screen")
	public void closePopup() {
		log.info("clossing up handled via ChromeOptions in BaseClass.");
	}

	@Then("User see pop up for delivery asking for enter location")
	public void verifyAddressPopup() {
	   hp=new HomePage(driver);
	   boolean status=hp.userSeeAddressPopUp();
	   assertThat("Address popup is not displayed", status,is(true));
	   
	}



	@Then("User type address as {string}")
	public void enterLocation(String location) {
		 log.info("user started typing addess in the adress bar");
	   hp.enterLocation(location);
	   log.info("Entered location in adress bar");
	}

	@Then("User select first auto populate drop down option")
	public void selectFirstAddress() {
	    log.info("choosing first suggested options");
	    hp.selectAddFromFirstOption();
	    log.info("clicked the first selected option");
	}

	@When("User navigate to details page")
	public void MapsToDetails() {
		log.info("validating deals page started.....");
		dp=new DealsPage(driver);
		String currentUrl=dp.dealsPageValidation();
		assertThat("deals not found in the url",currentUrl,containsString("deals"));
	   
	}

	@Then("User validate vegetarian radio button flag is off")
	public void validateVegFlag() {
		log.info("started validating vegetarian toggle switch");
		boolean status=dp.isVegetarianToggleOff();
	   assertThat("vegetarian flag is not off",status,is(true)); 
	}

	@Then("User clicks on Pizzas menu bar option")
	public void clickPizzaMenu() {
		log.info("clicking on pizza button started..");
		dp.clickOnPizza();
		log.info("user clicked on pizza button");
	}

	@When("User select add button of any pizza from Recommended")
	public void addPizza() {
	   log.info("user adding reccomended Pizza ");
	   pp= new PizzaPage(driver);
	   pp.addRecPizza();
	   
	}

	@Then("User see that the pizza is getting added under Your Basket")
	public void checkBasket() {
	    log.info("validation of item added in basket started..");
	    boolean status=pp.validatingItemInBasket();
	    assertThat("item is not displayed in basket",status,is(true));
	   
	}

	@Then("User validate pizza price plus Tax is checkout price")
	public void verifyTotalPrice() {
		log.info("Total check out price validation started..");
	    /*boolean status=pp.totalCheckOutPriceValidation();
	    assertThat("price mismatch",status,is(true));*/
		BigDecimal expVal=pp.calculateExpectedTotal();
		BigDecimal actVal=pp.getCheckOutPrice();
		initialPrice=actVal;
		assertThat("miss match occured",actVal,equalTo(expVal));
		
	}

	@Then("User validate checkout button contains Item count")
	public void verifyItemCount() {
		log.info("Verification of presnece of item count started..");
	    boolean status=pp.verifyPresenceOfItemCount();
	    assertThat("No item count present",status,is(true));
	    
	}

	@Then("User validate checkout button contains total price count")
	public void verifyButtonPrice() {
		log.info("Verification of presnece of check out price  count started..");
	   boolean status=pp.verifyCountOfCheckOutPrice();
	   assertThat("No check out price count present",status,is(true));
	}

	@Then("User clicks on Drinks option")
	public void clickDrinks() {
		log.info("clicking on drinks page started..");
	   dp.clickDrinksMenu();
	}

	@Then("User select Pepsi option to add into the Basket")
	public void addPepsi() {
	   log.info("adding pepsi from drinks started");
	   drp= new DrinksPage(driver);
	   drp.clcikOnPepsi(); 
	   log.info("Pepsi added--");
	   
	}

	@Then("User see {int} items are showing under checkout button")
	public void verifyMultipleItems(int expCount) {
	    log.info("validating multiple counts on check out is started..");
	    int actCount=drp.validatingMultipleItemInCheckOut();
	    assertThat("count missmatch",actCount,equalTo(expCount));
	}

	@Then("User see total price is now more than before")
	public void checkPriceIncrease() {
		log.info("started validating whether checkout price increased!");
		BigDecimal newPrice=pp.getCheckOutPrice();
		assertThat("price did not increase",newPrice,greaterThan(initialPrice));
	}

	@Then("User remove the Pizza item from Basket")
	public void removePizza() {
	    log.info("removing added pizza");
	    drp.clickingRemoveButton();
	    log.info("removed added pizza");
	}

	@Then("see Price tag got removed from the checkout button")
	public void checkPriceRemoved() {
	   log.info("checking whether price removed");
	   pp.waitUntilCheckoutPriceDisappears();
	   boolean status=pp.isCheckoutPricePresent();
	   assertThat("price did not remove yet",status,is(false));
	}

	@Then("User see {int} item showing in checkout button")
	public void verifySingleItem(int expectedCount) {
		 log.info("validating one item on check out is started..");
		int actualCount= drp.validatingMultipleItemInCheckOut();
		assertThat("value missmatched",actualCount,equalTo(expectedCount));
	}

	@Then("User Clicks on Checkout button")
	public void clickCheckout() {
		log.info("user clicking on check out button");
		drp.clickingOnCheckOut();
		log.info("user clicked on checkout button");
	}

	@Then("User see minimum order required pop up is getting displayed")
	public void verifyMinOrderError() {
	    log.info("user viewing minimum spend notify message");
	    String actualString=drp.fetchMinDeliverySpendText();
	    assertThat("no such pop up appears",actualString.contains("from minimum delivery spend"));
	}

}
