package pom;

import constants.ButtonNames;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import static constants.ButtonNames.DELETE_ADVERT_BUTTON;
import static constants.LogText.LOG_PUSH_BUTTON;

public class AdvertPage extends CommonPage {
    // Кнопка "Редактировать объявление"
    private final By RENEW_BUTTON =
            By.xpath(String.format("//button[text()='%s']", ButtonNames.RENEW_ADVERT_BUTTON));
    // Кнопка "Удалить"
    private final By DELETE_BUTTON =
            By.xpath(String.format("//button[text()='%s']", DELETE_ADVERT_BUTTON));

    // Нажать кнопку "Редактировать объявление"
    @Step(LOG_PUSH_BUTTON + "\"" + ButtonNames.RENEW_ADVERT_BUTTON + "\"")
    public void clickRenewAdvertButton() {
        clickButton(RENEW_BUTTON);
    }

    // Нажать кнопку "Удалить"
    @Step(LOG_PUSH_BUTTON + "\"" + DELETE_ADVERT_BUTTON + "\"")
    public void clickDeleteAdvertButton() {
        clickButton(DELETE_BUTTON);
    }
}