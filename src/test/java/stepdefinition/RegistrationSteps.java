package stepdefinition;

import maintests.RegistrationTest;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Story;
import static constants.ScenarioNames.REGISTRATION_SCENARIO;

@Story(REGISTRATION_SCENARIO)
public class RegistrationSteps extends RegistrationTest {
    @Before("@registration")
    public void setUp() {
        super.setUp();
    }

    @Given("The user is on registration page")
    public void goToRegistrationPage() {
        super.goToRegistrationPage();
    }

    @When("The user enters valid data")
    public void registerUser() {
        super.registerUser();
    }

    @When("The user enters already existing data")
    public void registerUserWithExistingData() {
        userData.registerUser();
        super.registerUser();
    }

    @Then("User name is displayed on the page")
    public void checkUserNameIsDisplayed() {
        super.userNameIsDisplayed();
    }

    @Then("Registration error message is displayed")
    public void errorMessageIsDisplayed() {
        super.registrationErrorMessageIsDisplayed();
    }
}