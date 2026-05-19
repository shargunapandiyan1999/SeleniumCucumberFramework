package stepdefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.pages.BookHotelPage;
import com.pages.LoginPage;
import com.pages.SearchPage;
import com.pages.SelectHotelPage;

import base.BaseClass;
import io.cucumber.java.en.*;
import utility.ExcelReader;

public class AdactinSteps {

	//WebDriver driver = BaseClass.getDriver();

	LoginPage login;
	SearchPage search;
	SelectHotelPage select;
	BookHotelPage book;

	@Given("user is on adactin page")
	public void user_is_on_page() {

	}

	@When("user login using excel data")
	public void user_login_using_excel_data() throws IOException {

		login = new LoginPage(BaseClass.getDriver());

		String username = ExcelReader.getData(1, 0);
		String password = ExcelReader.getData(1, 1);

		login.login(username, password);

		login.clickLogin();
	}

	@When("user search hotel using excel data")
	public void user_search_hotel_using_excel_data() throws IOException {

		search = new SearchPage(BaseClass.getDriver());

		search.selectLocation(ExcelReader.getData(1, 2));

		search.selectHotel(ExcelReader.getData(1, 3));

		search.roomType(ExcelReader.getData(1, 4));

		search.selectRooms(ExcelReader.getData(1, 5));

		search.enterDates(
				ExcelReader.getData(1, 6),
				ExcelReader.getData(1, 7));

		search.selectPeople(
				ExcelReader.getData(1, 8),
				ExcelReader.getData(1, 9));

		search.clickSearch();
	}

	@Then("user validates select hotel page")
	public void user_validates_select_hotel_page() {

		select = new SelectHotelPage(BaseClass.getDriver());

		Assert.assertTrue(select.validatePage());
	}

	@Then("user select hotel radio button")
	public void user_select_hotel_radio_button() {

		select.selectHotel();
	}

	@Then("user click continue button")
	public void user_click_continue_button() {

		select.clickContinue();
	}

	@Then("user enters booking details using excel data")
	public void user_enters_booking_details_using_excel_data() throws IOException {

		book = new BookHotelPage(BaseClass.getDriver());

		book.enterBookingDetails(

				ExcelReader.getData(1, 10),
				ExcelReader.getData(1, 11),
				ExcelReader.getData(1, 12),
				ExcelReader.getData(1, 13),
				ExcelReader.getData(1, 14),
				ExcelReader.getData(1, 15),
				ExcelReader.getData(1, 16),
				ExcelReader.getData(1, 17));
	}

	@Then("user clicks book now")
	public void user_clicks_book_now() {

		book.clickBook();
	}

	@Then("user clicks my itinerary button")
	public void user_clicks_my_itinerary_button() {

		book.clickMyItinerary();
	}
}