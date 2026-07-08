package pom;

import constants.TextFields;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import static constants.ButtonNames.MAKE_ACCOUNT_BUTTON;
import static constants.ErrorMessages.REGISTRATION_ERROR_MESSAGE_TEXT;
import static constants.TextFields.*;
import static constants.LogText.*;
import static utils.WaitUtils.waitToBeVisible;

// Страница регистрации
public class RegistrationPage extends CommonPage {
    // Текстовое поле "Email"
    private final By EMAIL_TEXTFIELD = By.name(EMAIL_TEXTFIELD_PARAM);
    // Текстовое поле "Пароль"
    private final By PASSWORD_TEXTFIELD = By.name(PASSWORD_TEXTFIELD_PARAM);
    // текстовое поле "Повторите пароль"
    private final By REPEAT_PASSWORD_TEXTFIELD = By.name(REPEAT_PASSWORD_TEXTFIELD_PARAM);
    // Кнопка "Создать аккаунт"
    private final By ACCOUNT_MAKING_BUTTON =
            By.xpath(String.format("//button[text()='%s']", MAKE_ACCOUNT_BUTTON));
    // Сообщение об ошибке регистрации
    private final By REGISTRATION_ERROR_MESSAGE =
            By.xpath(String.format("//span[text()='%s']", REGISTRATION_ERROR_MESSAGE_TEXT));

    // Заполнить текстовое поле "Email"
    @Step(LOG_FILL_TEXTFIELD + "\"" + TextFields.EMAIL_TEXTFIELD + "\"")
    public void setEmail(String email) {
        setTextfield(EMAIL_TEXTFIELD, email);
    }

    // Заполнить текстовое поле "Пароль"
    @Step(LOG_FILL_TEXTFIELD + "\"" + TextFields.PASSWORD_TEXTFIELD + "\"")
    public void setPassword(String password) {
        setTextfield(PASSWORD_TEXTFIELD, password);
    }

    // Заполнить текстовое поле "Повторите пароль"
    @Step(LOG_FILL_TEXTFIELD + "\"" + TextFields.REPEAT_PASSWORD_TEXTFIELD + "\"")
    public void setRepeatPassword(String password) {
        setTextfield(REPEAT_PASSWORD_TEXTFIELD, password);
    }

    // Нажать кнопку "Создать аккаунт"
    @Step(LOG_PUSH_BUTTON + "\"" + MAKE_ACCOUNT_BUTTON + "\"")
    public void clickRegistrationButton() {
        clickButton(ACCOUNT_MAKING_BUTTON);
    }

    // Зарегистрировать пользователя
    @Step(LOG_REGISTRATION_DONE)
    public void registerUser(String email, String password) {
        setEmail(email);
        setPassword(password);
        setRepeatPassword(password);
        clickRegistrationButton();
    }

    // Проверить сообщение об ошибке регистрации
    @Step("Проверка сообщения об ошибке при попытке зарегистрироваться повторно")
    public void registerErrorIsDisplayed() {
        waitToBeVisible(REGISTRATION_ERROR_MESSAGE);
    }
}