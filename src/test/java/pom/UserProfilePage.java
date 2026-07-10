package pom;

import static utils.WaitUtils.waitToBeVisible;

public class UserProfilePage extends CommonPage {
    // Проверить корректность отображения элемента на странице профиля пользователя
    public void elementInUserProfileDisplayed(String elementText) {
        waitToBeVisible(findElementByText(elementText));
    }
}