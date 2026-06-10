package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

		features="src\\test\\resources\\features\\TC_11RegisterUserAccount.feature",
		glue = {"StepDefination","hooks","commonStep"},
		monochrome = true,
		dryRun = false,
				plugin = {
					    "pretty",
					    "html:target/cucumber-reports/cucumber.html",
					    "json:target/cucumber.json"
					}

		)

public class StepRunner  extends AbstractTestNGCucumberTests {



}
