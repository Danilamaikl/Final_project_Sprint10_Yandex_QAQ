package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import static com.codeborne.selenide.Selenide.*;

public class CommonPage {
    // Нажать на кнопку
    public void clickButton(By locator) {
        $(locator).click();
    }

    // Удалить старый и ввести новый текст в текстовое поле
    public void setTextfield(By locator, String newValue) {
        deleteTextFromTextfield(locator);
        sendKeys(locator, newValue);
    }

    // Удалить текст из текстового поля
    private void deleteTextFromTextfield(By locator) {
        $(locator).isEnabled();
        $(locator).clear();
        $(locator).click();
    }

    // Получить текст элемента
    public String getText(By locator) {
        return $(locator).getText();
    }

    // Отправить кнопку элементу
    public void sendKeys(By locator, Keys key) {
        $(locator).sendKeys(key);
    }

    // Отправить строку в элемент
    public void sendKeys(By locator, String keys) {
        $(locator).sendKeys(keys);
    }

    // Найти элемент по тексту
    public By findElementByText(String text) {
        return By.xpath(String.format("//*[text()='%s']", text));
    }
}