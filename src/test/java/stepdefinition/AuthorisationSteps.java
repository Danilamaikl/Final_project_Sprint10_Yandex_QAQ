package stepdefinition;

import maintests.AuthorisationTest;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Story;
import static constants.ScenarioNames.AUTHORISATION_SCENARIO;

@Story(AUTHORISATION_SCENARIO)
public class AuthorisationSteps extends AuthorisationTest {
    @Before("@authorisation")
    public void setUp() {
        super.setUp();
    }

    @Given("The user is on login page")
    public void openLoginPage() {
        super.goToLoginPage();
    }

    @When("The user enters correct data")
    public void loginUser() {
        super.loginUser();
    }

    @Then("User name is displayed")
    public void checkUserNameIsDisplayed() {
        super.userNameIsDisplayed();
    }
}