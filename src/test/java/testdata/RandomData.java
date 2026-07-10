package testdata;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import utils.HttpManager;
import static constants.Hosts.HOMEPAGE_URL;

public class RandomData {
    protected HttpManager httpManager = new HttpManager(HOMEPAGE_URL);
    protected Response response;

    private static final Faker FAKER = new Faker();

    // Получить рандомный пароль
    public static String getRandomPassword() {
        return FAKER.internet().password();
    }

    // Получить рандомный имейл
    public static String getRandomEmail() {
        return FAKER.internet().emailAddress();
    }

    // Получить рандомную цену
    public static Integer getRandomPrice() {
        return FAKER.number().numberBetween(100, 1000);
    }
}