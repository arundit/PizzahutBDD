package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
	features= {"./src/main/resources/features/PizzaHut.feature"},
	glue= {"stepDefinitions","hooks"},
	dryRun=false,
	monochrome=true,
	tags= "@Smoke",
	plugin = {
				        "pretty",
				        "html:target/cucumber-report.html",
				        "json:target/cucumber.json",
				        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
				    })

public class RunnerClass {
	
	
}

		