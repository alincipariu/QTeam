package steps;

import io.cucumber.java.en.*;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @Given("User is on SauceDemo login page")
    public void userIsOnLoginPage() {
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_username_and_password(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
    }

    @When("User clicks login button")
    public void user_clicks_login_button() {
        loginPage.clickLogin();
    }

    @Then("Inventory page should be displayed")
    public void inventory_page_should_be_displayed() {
        Assert.assertTrue(inventoryPage.isDisplayed());
    }

    @Then("Error message {string} should be shown")
    public void error_message_should_be_shown(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage,
                "Error message does not match!");
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
