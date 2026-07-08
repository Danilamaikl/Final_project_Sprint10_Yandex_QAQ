package utils;

import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Класс с методми ожидания веб-элементов
 */
public class WaitUtils {
    // Задержка в секундах по умолчанию
    private static final int DEFAULT_TIMEOUT_SECONDS = 5;

    /**
     * Метод ожидает когда веб-элемент станет виден в течении времени по умолчанию
     *
     * @param locator локатор веб-элемента страницы
     */
    public static void waitToBeVisible(By locator) {
        new WebDriverWait(Selenide.webdriver().driver().getWebDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}