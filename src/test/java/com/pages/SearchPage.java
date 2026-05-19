package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utility.UtilityClass;

public class SearchPage extends UtilityClass {
	WebDriver driver;

	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "location")
	WebElement location;

	@FindBy(id = "hotels")
	WebElement hotels;

	@FindBy(id = "room_type")
	WebElement roomType;

	@FindBy(id = "room_nos")
	WebElement rooms;

	@FindBy(id = "datepick_in")
	WebElement checkin;

	@FindBy(id = "datepick_out")
	WebElement checkout;

	@FindBy(id = "adult_room")
	WebElement adults;

	@FindBy(id = "child_room")
	WebElement children;

	@FindBy(id = "Submit")
	WebElement searchBtn;

//	public void fillSearch(String loc, String hotel, String type, String room, String in, String out, String adult,
//			String child) {
//		//new Select(location).deselectByVisibleText(loc);
//		selctByText(location, loc);
//		new Select(hotels).selectByVisibleText(hotel);
//        new Select(roomType).selectByVisibleText(type);
//        //new Select(rooms).selectByValue(room);
//        selectByValue(rooms, room);
//
//        checkin.clear(); checkin.sendKeys(in);
//        checkout.clear(); checkout.sendKeys(out);
//
//        new Select(adults).selectByValue(adult);
//        new Select(children).selectByValue(child);
//	}
	
	public void selectLocation(String loc) {
	    new Select(location).selectByVisibleText(loc);
	}

	public void selectHotel(String hotelName) {
	    new Select(hotels).selectByVisibleText(hotelName);
	}

	public void roomType(String type) {
	    new Select(roomType).selectByVisibleText(type);
	}

	public void selectRooms(String room) {
	    new Select(rooms).selectByValue(room);
	}

	public void enterDates(String in, String out) {
	    checkin.clear();
	    checkin.sendKeys(in);

	    checkout.clear();
	    checkout.sendKeys(out);
	}

	public void selectPeople(String adult, String child) {
	    new Select(adults).selectByValue(adult);
	    new Select(children).selectByValue(child);
	}
	
	public void clickSearch() {
        searchBtn.click();
    }

}
