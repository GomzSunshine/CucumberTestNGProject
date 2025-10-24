package parallel;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import com.qa.factory.DriverFactory;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HomePageSteps {

	private LoginPage loginpage = new LoginPage(DriverFactory.getDriver());
	private HomePage homepage;
	String title;

	@Given("user is already logged in to application")
	public void user_is_already_logged_in_to_application(DataTable dataTable) {
		List<Map<String, String>> usercredentials = dataTable.asMaps();
		String username = usercredentials.get(0).get("username");
		String password = usercredentials.get(0).get("password");
		DriverFactory.getDriver().get("http://leaftaps.com/opentaps/control/main");
		homepage = loginpage.doLogin(username, password);

	}

	@Given("user is on homepage")
	public void user_is_on_homepage() {
		title = homepage.getHomePageTitle();
		System.out.println("Title of homepage" + title);
	}

	@Then("user gets the top menu values")
	public void user_gets_the_top_menu_values(DataTable menuItemsTable) {
		List<String> expectedMenuItems = menuItemsTable.asList();
		System.out.println("Expected menu list " + expectedMenuItems);

		List<String> actualMenuItems = homepage.getTopMenuLists();
		System.out.println("Actual menu list" + actualMenuItems);

		Assert.assertTrue(expectedMenuItems.containsAll(actualMenuItems));

	}

	@Then("top menu section count should be {int}")
	public void top_menu_section_count_should_be(Integer expectedSectionCount) {
		Assert.assertTrue(homepage.getTopMenuListCount() == expectedSectionCount);
	}

}
