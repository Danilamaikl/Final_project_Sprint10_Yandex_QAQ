package pom;

import constants.ButtonNames;
import constants.TextFields;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static constants.TextFields.*;
import static constants.LogText.*;

// Страница авторизации
public class LoginPage extends CommonPage {
    // Поле "Email"
    private final By EMAIL_TEXTFIELD = By.name(EMAIL_TEXTFIELD_PARAM);
    // Поле "Пароль"
    private final By PASSWORD_TEXTFIELD = By.name(PASSWORD_TEXTFIELD_PARAM);
    // Кнопка "Войти"
    private final By LOG_IN_BUTTON =
            By.xpath(String.format("//button[text()='%s']", ButtonNames.LOGIN_BUTTON));
    // Кнопка "Нет аккаунта"
    private final By REGISTR_BUTTON =
            By.xpath(String.format("//button[text()='%s']", ButtonNames.REGISTRATION_BUTTON));

    // Внести значение в текстовое поле "Email"
    @Step(LOG_FILL_TEXTFIELD + "\"" + TextFields.EMAIL_TEXTFIELD + "\"")
    public void setEmail(String email) {
        setTextfield(EMAIL_TEXTFIELD, email);
    }

    // Внести значение в текстовое поле "Пароль"
    @Step(LOG_FILL_TEXTFIELD + "\"" + TextFields.PASSWORD_TEXTFIELD + "\"")
    public void setPassword(String password) {
        setTextfield(PASSWORD_TEXTFIELD, password);
    }

    // Нажать кнопку "Войти"
    @Step(LOG_PUSH_BUTTON + "\"" + ButtonNames.LOGIN_BUTTON + "\"")
    public void clickLoginButton() {
        clickButton(LOG_IN_BUTTON);
    }

    // Нажать кнопку "Нет аккаунта"
    @Step(LOG_PUSH_BUTTON + "\"" + ButtonNames.REGISTRATION_BUTTON + "\"")
    public void clickRegistrationButton() {
        clickButton(REGISTR_BUTTON);
    }

    // Авторизация
    @Step(LOG_AUTHORISATION_DONE)
    public void authoriseUser(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }
}