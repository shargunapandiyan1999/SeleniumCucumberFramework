package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookHotelPage {
	WebDriver driver;

	public BookHotelPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "first_name")
	WebElement first;
	@FindBy(id = "last_name")
	WebElement last;
	@FindBy(id = "address")
	WebElement address;
	@FindBy(id = "cc_num")
	WebElement card;
	@FindBy(id = "cc_type")
	WebElement type;
	@FindBy(id = "cc_exp_month")
	WebElement month;
	@FindBy(id = "cc_exp_year")
	WebElement year;
	@FindBy(id = "cc_cvv")
	WebElement cvv;
	@FindBy(id = "book_now")
	WebElement bookBtn;
	@FindBy(id = "my_itinerary")
	WebElement itinerary;

//	public void enterDetails() {
//		first.sendKeys("pandi");
//		last.sendKeys(" S");
//		address.sendKeys("11/87, \n padapai, \n kilaku mada street, \n Chennai");
//		card.sendKeys("9876543210987651");
//
//		new Select(type).selectByIndex(1);
//		new Select(month).selectByIndex(2);
//		new Select(year).selectByIndex(4);
//
//		cvv.sendKeys("4321");
//
//	}

	public void enterBookingDetails(String fname, String lname, String addr, String ccnum, String cctype,
			String expMonth, String expYear, String cvvNum) {

		first.sendKeys(fname);
		last.sendKeys(lname);
		address.sendKeys(addr);
		card.sendKeys(ccnum);
		
		new Select(type).selectByVisibleText(cctype);
		new Select(month).selectByVisibleText(expMonth);
		new Select(year).selectByVisibleText(expYear);
		
		cvv.sendKeys(cvvNum);
	}

	public void clickBook() {
		bookBtn.click();
	}

	public void clickMyItinerary() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("order_no")));

		wait.until(ExpectedConditions.elementToBeClickable(itinerary));

		itinerary.click();
	}

}
