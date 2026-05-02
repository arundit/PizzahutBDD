package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import testBase.BaseClass;

public class Hooks extends BaseClass{
	@Before
	public void settingUpProcess(Scenario scenario) throws Exception {
		super.setUp();
		log.info("Starting Scenario "+scenario.getName());		
		
	}
	@After
	public void closingOperation(Scenario scenario) throws Exception {
		
		if(scenario.isFailed()&& driver != null)
		{
			log.error("Scenario FAILED: " + scenario.getName());
			byte[]screenshot=captureScreenAsBytes();
			scenario.attach(screenshot, "image/png", scenario.getName());
		}
		else 
		{
	        log.info("Scenario PASSED: " + scenario.getName());
	    }
		
		super.tearDown();
		
	}

}
