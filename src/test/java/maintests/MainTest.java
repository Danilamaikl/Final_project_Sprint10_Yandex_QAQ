package maintests;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import pom.*;
import testdata.AdvertData;
import testdata.UserData;
import static constants.LogText.*;

@Log4j2
public class MainTest {
    public UserData userData;
    public AdvertData advertData;
    public MainPage mainPage;
    public LoginPage loginPage;
    public RegistrationPage registrationPage;
    public MakeAdvertPage makeAdvertPage;
    public AdvertPage advertPage;
    public UserProfilePage userProfilePage;

    @Step(LOG_MAKE_TESTDATA)
    public void setUp() {
        log.info(LOG_MAKE_TESTDATA);
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        makeAdvertPage = new MakeAdvertPage();
        advertPage = new AdvertPage();
        userProfilePage = new UserProfilePage();
        userData = new UserData();
        advertData = new AdvertData();
        userData.makeUser();
        advertData.makeAdvert();
    }

    public void tearDown() {
        log.info(LOG_TEARDOWN);
        Selenide.closeWebDriver();
    }
}