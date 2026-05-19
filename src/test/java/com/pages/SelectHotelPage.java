package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectHotelPage {

	WebDriver driver;

	public SelectHotelPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "radiobutton_0")
	WebElement radio;
	@FindBy(id = "continue")
	WebElement contBtn;

	public boolean validatePage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(radio));
		return radio.isDisplayed();
		
	}

	public void selectHotel() {
		radio.click();
	}

	public void clickContinue() {
		contBtn.click();
	}
}
