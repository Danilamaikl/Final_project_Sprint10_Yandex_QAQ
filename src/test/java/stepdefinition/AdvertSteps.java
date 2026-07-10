package stepdefinition;

import maintests.AdvertTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Story;
import static constants.Method.*;
import static constants.ScenarioNames.ADVERT_SCENARIO;

@Story(ADVERT_SCENARIO)
public class AdvertSteps extends AdvertTest {
    @Before("@advert")
    public void setUp() {
        super.setUp();
    }

    @After(value = "@makeAdvert")
    public void deleteAdvertApiAfterUiCreation() {
        deleteAdvert(API);
    }

    @After(value = "@renewAdvert")
    public void deleteAdvertApi() {
        deleteAdvert(API);
    }

    @Given("The user is authorized")
    public void userLogin() {
        super.userLogin();
    }

    @Given("Advert is made")
    public void makeAdvertWithApi() {
        super.makeAdvertWithApi();
    }

    @When("The user makes advert")
    public void makeAdvert() {
        super.makeAdvert();
    }

    @When("The user renews advert")
    public void renewAdvert() {
        super.renewAdvert();
    }

    @When("The user deletes advert")
    public void deleteAdvert() {
        super.deleteAdvert(UI);
    }

    @Then("Advert is displayed")
    public void checkIfAdvertIsDisplayed() {
        super.checkAdvertVisibility();
    }

    @Then("Advert is renewed")
    public void checkAdvertIsRenewed() {
        super.checkAdvertPrice();
    }

    @Then("There is no adverts on user profile page")
    public void checkIFAdvertExists() {
        super.advertIsnotDisplayed();
    }
}