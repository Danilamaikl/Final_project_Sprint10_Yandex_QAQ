package pom;

import constants.ButtonNames;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import static constants.ButtonNames.*;
import static constants.TextFields.WANTTOBUY_TEXTFIELD_PARAM;
import static constants.TextFields.WANTTOBUY_TEXTFIELD;
import static constants.LogText.LOG_FILL_TEXTFIELD;
import static constants.LogText.LOG_PUSH_BUTTON;
import static utils.WaitUtils.waitToBeVisible;

// Главная страница
public class MainPage extends CommonPage {
    // Кнопка "Вход и регистрация"
    private final By LOGIN_AND_REGISTRATION_BUTTON =
            By.xpath(String.format("//button[text()='%s']", ButtonNames.LOGIN_AND_REGISTRATION_BUTTON_NAME));
    // Кнопка "Разместить объявление"
    private final By MAKE_AD_BUTTON =
            By.xpath(String.format("//button[text()='%s']", MAKE_ADVERT_BUTTON_NAME));
    // Кнопка профиля пользователя
    private final By USER_PROFILE_BUTTON = By.className(USER_PROFILE_BUTTON_CLASSNAME);
    // Имя пользователя на главной
    private final By USERNAME_TITLE = By.xpath("//*[contains(@class,'profileText name')]");
    // Текст "Я хочу купить..."
    private final By IWANTTTOBUY_TEXT = By.name(WANTTOBUY_TEXTFIELD_PARAM);

    // Нажать кнопку "Вход и регистрация"
    @Step(LOG_PUSH_BUTTON + "\"" + ButtonNames.LOGIN_AND_REGISTRATION_BUTTON_NAME + "\"")
    public void clickLoginButton() {
        clickButton(LOGIN_AND_REGISTRATION_BUTTON);
    }

    // Нажать кнопку "Разместить объявление"
    @Step(LOG_PUSH_BUTTON + "\"" + MAKE_ADVERT_BUTTON_NAME + "\"")
    public void clickMakeAdvertButton() {
        clickButton(MAKE_AD_BUTTON);
    }

    // Нажать кнопку "Профиль пользователя"
    @Step(LOG_PUSH_BUTTON + "\"" + ButtonNames.USER_PROFILE_BUTTON_NAME + "\"")
    public void clickProfileButton() {
        clickButton(USER_PROFILE_BUTTON);
    }

    // Поиск объявления
    @Step(LOG_FILL_TEXTFIELD + "\"" + WANTTOBUY_TEXTFIELD + "\"")
    public void setSearch(String searchText) {
        setTextfield(IWANTTTOBUY_TEXT, searchText);
        sendKeys(IWANTTTOBUY_TEXT, Keys.RETURN);
    }

    // Получить имя пользователя
    public String getUserName() {
        return getText(USERNAME_TITLE).replace(".", "");
    }

    // Проверить видимость элемента
    public void elementsDisplayed(String elementText) {
        waitToBeVisible(findElementByText(elementText));
    }

    // Перейти к объявлению
    public void findAndClickAdvert(String advertName) {
        setSearch(advertName);
        clickButton(findElementByText(advertName));
    }
}