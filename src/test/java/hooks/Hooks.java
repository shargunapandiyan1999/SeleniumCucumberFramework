package hooks;

import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Parameters;

import base.BaseClass;
import config.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.ScreenShotUtil;

public class Hooks extends BaseClass {

	Logger log = LogManager.getLogger(Hooks.class);

	@Before
	@Parameters("browser")
	public void setUp() throws IOException {

		ConfigReader c = new ConfigReader();
		
		String browser = System.getProperty("browser");
		
		if (browser == null) {
			browser = c.getBrowser();
		}
		
		System.out.println("Thread ID : " + 
		Thread.currentThread().getId());
		System.out.println("Browser : " + browser);
		
		log.info("Launching Browser : " + browser);

		launchBrowser(browser);

		log.info("Opening URL");

		openUrl(c.getUrl());

	}

	@After
	public void tearDown(Scenario scenario) throws IOException {

		if (scenario.isFailed()) {

			log.error("Scenario faild : " + scenario.getName());
			ScreenShotUtil.caputre(scenario.getName());
		} else {

			log.info("Scenario passed : " + scenario.getName());
		}
		closeBrowser();
		log.info("Browser closed");
	}
}
