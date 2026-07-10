package testdata;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.Getter;
import pojo.UserRequestBody;
import pojo.UserResponseBody;
import static constants.LogText.LOG_TEST_DATA_READY;
import static constants.LogText.LOG_GENERATE_TEST_DATA;
import static constants.Hosts.URL_API_USER_LOGIN;
import static constants.Hosts.URL_API_USER_REGISTRATION;

@Getter
public class UserData extends RandomData {
    private UserRequestBody userDataBody = new UserRequestBody();
    protected String userToken;

    // Создать рандомного пользователя
    @Step(LOG_GENERATE_TEST_DATA)
    public void makeUser() {
        userDataBody = userDataBody.toBuilder()
                .email(RandomData.getRandomEmail())
                .password(RandomData.getRandomPassword())
                .build();
        Allure.step(LOG_TEST_DATA_READY + userDataBody.toString());
    }

    // Создать рандомного пользователя через api
    public void registerUser() {
        response = httpManager.httpPost(URL_API_USER_REGISTRATION, userDataBody);
        collectUserToken();
    }

    // Получить имя пользователя
    public String getUserName() {
        Response loginResponse = httpManager.httpPost(URL_API_USER_LOGIN, userDataBody);

        String name = loginResponse.jsonPath().getString("user.name");

        if (name == null) {
            name = loginResponse.jsonPath().getString("[0].user.name");
        }

        return name;
    }

    // Получить токен пользователя
    public void collectUserToken() {
        userToken = response.jsonPath().getString("access_token.access_token");

        if (userToken == null) {
            userToken = response.jsonPath().getString("[0].access_token.access_token");
        }
    }
}