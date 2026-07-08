package maintests;

import constants.Method;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import static com.codeborne.selenide.Selenide.open;
import static constants.TextFields.EMPTY_ADVERT_TEXTFIELD;
import static constants.LogText.*;
import static constants.Hosts.HOMEPAGE_URL;
import static testdata.RandomData.getRandomPrice;

@Log4j2
public class AdvertTest extends MainTest {
    private final String newPrice = getRandomPrice().toString();

    // Авторизация
    public void userLogin() {
        log.info(LOG_ENTER_LOGIN_DATA);
        userData.registerUser();
        open(HOMEPAGE_URL);
        mainPage.clickLoginButton();
        loginPage.authoriseUser(
                userData.getUserDataBody().getEmail(),
                userData.getUserDataBody().getPassword()
        );
    }

    // Создать объявление
    public void makeAdvert() {
        log.info(LOG_MAKE_ADVERT);
        mainPage.clickMakeAdvertButton();
        makeAdvertPage.makeAdvert(
                advertData.getAdvertBody().getName(),
                advertData.getAdvertBody().getPrice().toString(),
                advertData.getAdvertBody().getDescription()
        );
    }

    // Отредактировать объявление
    public void renewAdvert() {
        log.info(LOG_RENEW_ADVERT);
        mainPage.findAndClickAdvert(advertData.getAdvertBody().getName());
        advertPage.clickRenewAdvertButton();
        makeAdvertPage.changeAdvertPrice(newPrice);
    }

    // Создать объявление через api
    public void makeAdvertWithApi() {
        advertData.makeNewAdvert(userData.getUserToken());
    }

    // Проверить видимость объявления на странице
    @Step(LOG_CHECK_ADVERT_VISIBILITY)
    public void checkAdvertVisibility() {
        log.info(LOG_CHECK_ADVERT_VISIBILITY);
        mainPage.setSearch(advertData.getAdvertBody().getName());
        mainPage.elementsDisplayed(advertData.getAdvertBody().getName());
    }

    // Проверить наличие надписи "Здесь пока пусто..."
    @Step(LOG_CHECK_INSCRIPTION)
    public void advertIsnotDisplayed() {
        log.info(LOG_CHECK_INSCRIPTION);
        mainPage.clickProfileButton();
        userProfilePage.elementInUserProfileDisplayed(EMPTY_ADVERT_TEXTFIELD);
    }

    // Проверить корректность отображения цены в объявлении
    @Step(LOG_CHECK_PRICE)
    public void checkAdvertPrice() {
        log.info(LOG_CHECK_PRICE);
        mainPage.setSearch(advertData.getAdvertBody().getName());
        mainPage.elementsDisplayed(String.format("%s ₽", newPrice));
    }

    // Удалить объявление через api
    @Step(LOG_DELETE_ADVERT_WITH_API)
    public void deleteAdvert(Method actionType) {
        switch (actionType) {
            case API:
                advertData.deleteAdvert(userData.getUserToken());
                break;
            case UI:
                findAndDeleteAdvert();
                break;
        }
    }

    // Удалить объявление через ui
    public void findAndDeleteAdvert() {
        log.info(LOG_DELETE_ADVERT_WITH_UI);
        mainPage.findAndClickAdvert(advertData.getAdvertBody().getName());
        advertPage.clickDeleteAdvertButton();
    }
}