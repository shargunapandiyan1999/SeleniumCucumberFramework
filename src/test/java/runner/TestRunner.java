package runner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@CucumberOptions(
		features = "src/test/resources",
		glue = {"stepdefinition", "hooks"},
		monochrome = true,
		plugin = {
				"pretty",
				"html:target/cucumber-report.html",
				"json:target/cucumber.json",
				"junit:target/cucumber.xml"
		}
		)
public class TestRunner extends AbstractTestNGCucumberTests {
	
}
