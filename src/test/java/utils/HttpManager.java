package utils;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.builder.MultiPartSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class HttpManager {
    private static final int DEFAULT_TIME_IN_MILLISECONDS = 5000;

    public HttpManager(String baseUrl) {
        RestAssured.baseURI = baseUrl;
        RestAssured.defaultParser = Parser.JSON;
    }

    private RestAssuredConfig getConfig() {
        return RestAssuredConfig.config().httpClient(
                HttpClientConfig.httpClientConfig()
                        // Connection timeout
                        .setParam("http.connection.timeout", DEFAULT_TIME_IN_MILLISECONDS)
                        // Read timeout
                        .setParam("http.socket.timeout", DEFAULT_TIME_IN_MILLISECONDS)
                        // Connection request timeout
                        .setParam("http.connection-manager.timeout", DEFAULT_TIME_IN_MILLISECONDS)
        )
                ;
    }

    /**
     * Вызов метода POST
     *
     * @param path путь до API
     * @param body тело запроса API
     * @return объект Response для дальнейшей обработки
     */
    @Step("Выполняем вызов POST на метод {0}")
    public Response httpPost(String path, Object body) {
        return given().config(getConfig()).contentType(ContentType.JSON).and().body(body).when().post(path);
    }

    /**
     * Вызов метода POST
     *
     * @param path       путь до API
     * @param multiParts парметры multiParts запроса
     * @return объект Response для дальнейшей обработки
     */
    @Step("Выполняем вызов POST на метод {0}")
    public Response httpPost(String path, Map<String, String> multiParts, String userToken) {
        RequestSpecification request = given().config(getConfig())
                .contentType(ContentType.MULTIPART)
                .auth().oauth2(userToken);

        multiParts.forEach((key, value) -> {
            if (value != null) {
                request.multiPart(
                        new MultiPartSpecBuilder(value)
                                .controlName(key)
                                .charset(StandardCharsets.UTF_8)
                                .build()
                );
            }
        });

        return request
                .when().post(path);
    }

    /**
     * Вызов метода DELETE с токеном пользователя
     *
     * @param path      путь до API
     * @param userToken токен пользователя
     */
    @Step("Выполняем вызов DELETE на метод {0}")
    public void httpDelete(String path, Object param, String userToken) {
        given().config(getConfig()).auth().oauth2(userToken).delete(path + "/" + param);
    }
}