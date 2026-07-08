package maintests;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import static com.codeborne.selenide.Selenide.open;
import static constants.LogText.LOG_CHECK_USERNAME;
import static constants.LogText.LOG_ENTER_REGISTRATION_DATA;
import static constants.LogText.LOG_GO_TO_REGISTRATION_PAGE;
import static constants.FallenTestErrorMessages.ERROR_MESSAGE;
import static constants.Hosts.HOMEPAGE_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Log4j2
public class RegistrationTest extends MainTest {

    // Регистрация
    public void registerUser() {
        log.info(LOG_ENTER_REGISTRATION_DATA);
        registrationPage.registerUser(
                userData.getUserDataBody().getEmail(),
                userData.getUserDataBody().getPassword()
        );
    }

    // Проверить сообщение об ошибке при попытке зарегистрироваться повторно
    public void registrationErrorMessageIsDisplayed() {
        registrationPage.registerErrorIsDisplayed();
    }

    // Перейти на страницу регистрации
    public void goToRegistrationPage() {
        log.info(LOG_GO_TO_REGISTRATION_PAGE);
        open(HOMEPAGE_URL);
        mainPage.clickLoginButton();
        loginPage.clickRegistrationButton();
    }

    // Проверить корректность отображения имени пользователя
    @Step(LOG_CHECK_USERNAME)
    public void userNameIsDisplayed() {
        log.info(LOG_CHECK_USERNAME);
        assertEquals(userData.getUserName(), mainPage.getUserName(), ERROR_MESSAGE);
    }
}