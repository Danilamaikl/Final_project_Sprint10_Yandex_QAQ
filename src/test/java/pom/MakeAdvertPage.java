package pom;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import static constants.ButtonNames.POST_ADVERT_BUTTON;
import static constants.ButtonNames.SAVE_CHANGES_BUTTON;
import static constants.TextFields.*;
import static constants.LogText.*;

// Страница создания объявления
public class MakeAdvertPage extends CommonPage {
    // Поле "Название"
    private final By TEXTFIELD_NAME = By.name(ADVERT_NAME_TEXTFIELD_PARAM);
    // Поле "Стоимость"
    private final By TEXTFIELD_PRICE = By.name(PRICE_TEXTFIELD_PARAM);
    // Поле "Описание товара"
    private final By TEXTFIELD_DESCRIPTION =
            By.xpath(String.format("//textarea[@name='%s']", DESCRIPTION_TEXTFIELD_PARAM));
    // Кнопка "Опубликовать"
    private final By ADVERT_POSTING_BUTTON =
            By.xpath(String.format("//button[text()='%s']", POST_ADVERT_BUTTON));
    // Кнопка "Сохранить изменения"
    private final By CHANGES_SAVING_BUTTON =
            By.xpath(String.format("//button[text()='%s']", SAVE_CHANGES_BUTTON));

    // Заполнить текстовое поле "Название"
    @Step(LOG_FILL_TEXTFIELD + "\"" + ADVERT_NAME_TEXTFIELD + "\"")
    public void setName(String newName) {
        setTextfield(TEXTFIELD_NAME, newName);
    }


    // Заполнить текстовое поле "Стоимость"
    @Step(LOG_FILL_TEXTFIELD + "\"" + PRICE_TEXTFIELD + "\"")
    public void setPrice(String newPrice) {
        setTextfield(TEXTFIELD_PRICE, newPrice);
    }

    // Заполнить текстовое поле "Описание"
    @Step(LOG_FILL_TEXTFIELD + "\"" + DESCRIPTION_TEXTFIELD + "\"")
    public void setDescription(String newDescription) {
        setTextfield(TEXTFIELD_DESCRIPTION, newDescription);
    }

    // Нажать кнопку "Опубликовать"
    @Step(LOG_PUSH_BUTTON + "\"" + POST_ADVERT_BUTTON + "\"")
    public void clickPostAdvertButton() {
        clickButton(ADVERT_POSTING_BUTTON);
    }

    // Нажать кнопку "Сохранить изменения"
    @Step(LOG_PUSH_BUTTON + "\"" + SAVE_CHANGES_BUTTON + "\"")
    public void clickSaveChangesButton() {
        clickButton(CHANGES_SAVING_BUTTON);
    }

    // Создать объявление
    @Step(LOG_MAKE_ADVERT)
    public void makeAdvert(String newName, String newPrice, String description) {
        setName(newName);
        setPrice(newPrice);
        setDescription(description);
        clickPostAdvertButton();
    }

    // Изменить цену
    @Step(LOG_MAKE_ADVERT)
    public void changeAdvertPrice(String newPrice) {
        setPrice(newPrice);
        clickSaveChangesButton();
    }
}