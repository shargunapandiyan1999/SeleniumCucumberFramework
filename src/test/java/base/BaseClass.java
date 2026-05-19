	package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	public static void launchBrowser(String browser) {

		WebDriver driver = null;

		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;

		default:
			throw new RuntimeException("Invalid browser : " + browser);
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		tlDriver.set(driver);
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static void openUrl(String url) {
		getDriver().get(url);
	}

	public static void closeBrowser() {
		if (getDriver() != null) {
			getDriver().quit();
			tlDriver.remove();
		}
	}
}
