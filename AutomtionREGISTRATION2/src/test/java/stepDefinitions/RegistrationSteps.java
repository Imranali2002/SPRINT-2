package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.RegistrationPage;
import tests.BaseTest;

public class RegistrationSteps extends BaseTest {

    RegistrationPage registrationPage;

    @Given("I am on the registration page")
    public void i_am_on_the_registration_page() {
        registrationPage = new RegistrationPage(driver);
    }

    @When("I enter registration details {string} {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void i_enter_registration_details(String fName, String lName, String phone, String email,
                                             String addr, String city, String state, String zip,
                                             String user, String pass) {
        registrationPage.registerUser(fName, lName, phone, email, addr, city, state, zip, user, pass, pass);
    }

    @Then("I should see the registration success page")
    public void i_should_see_the_registration_success_page() {
        Assert.assertTrue(driver.getPageSource().contains("Thank you for registering"),
                "Registration Failed!");
    }
}
