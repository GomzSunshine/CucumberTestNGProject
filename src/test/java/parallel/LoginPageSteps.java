package parallel;

import org.testng.Assert;

import com.qa.factory.DriverFactory;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageSteps {
	private static String title;
	private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
	private HomePage homePage = new HomePage(DriverFactory.getDriver());

	@Given("User is on login page")
	public void user_is_on_login_page() {
		DriverFactory.getDriver().get("http://leaftaps.com/opentaps/control/main");

	}

	@When("user gets the title of the page")
	public void user_gets_the_title_of_the_page() {
		title = loginPage.getPageTitle();
		System.out.println("Login page title is " + title);

	}

	@And("page title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		Assert.assertTrue(title.contains(expectedTitle));
	}

	@When("user enters username {string}")
	public void user_enters_username(String username) {
		loginPage.enterUserName(username);
	}

	@When("user enters password {string}")
	public void user_enters_password(String password) {
		loginPage.enterPassword(password);
	}

	@When("user clicks on Login button")
	public void user_clicks_on_login_button() {
		loginPage.clickOnLogin();
	}

	@Then("user clicks on crmsfa image icon")
	public void user_clicks_on_crmsfa_image_icon() {
		loginPage.clickCrmSfaButton();
	}

	@Then("the user gets the home page title")
	public void the_user_gets_the_home_page_title() {
		title = homePage.getHomePageTitle();
		System.out.println("Title of homepage is " + title);
	}

}
