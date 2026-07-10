package maintests;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import static com.codeborne.selenide.Selenide.open;
import static constants.LogText.*;
import static constants.FallenTestErrorMessages.ERROR_MESSAGE;
import static constants.Hosts.HOMEPAGE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Log4j2
public class AuthorisationTest extends MainTest {

    // Авторизация
    public void loginUser() {
        log.info(LOG_ENTER_LOGIN_DATA);
        userData.registerUser();
        loginPage.authoriseUser(
                userData.getUserDataBody().getEmail(),
                userData.getUserDataBody().getPassword()
        );
    }

    // Перейти на страницу авторизации
    public void goToLoginPage() {
        log.info(LOG_OPEN_LOGIN_PAGE);
        open(HOMEPAGE_URL);
        mainPage.clickLoginButton();
    }

    // Проверить корректность отображения имени
    @Step(LOG_CHECK_USERNAME)
    public void userNameIsDisplayed() {
        log.info(LOG_CHECK_USERNAME);
        assertEquals(userData.getUserName(), mainPage.getUserName(), ERROR_MESSAGE);
    }
}