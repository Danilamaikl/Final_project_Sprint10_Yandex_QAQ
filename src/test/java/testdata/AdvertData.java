package testdata;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import lombok.Getter;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import pojo.AdvertBody;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import static constants.AdvertParameters.*;
import static constants.LogText.*;
import static constants.Hosts.URL_API_CREATE_LISTING;
import static constants.Hosts.URL_API_LISTINGS;

// Создать / удалить объявление через api
@Getter
@Log4j2
public class AdvertData extends RandomData {
    private AdvertBody advertBody = new AdvertBody();
    private final List<Integer> advertsIdList = new ArrayList<>();

    // Создать рандомное объявление
    @Step(LOG_MAKE_RANDOM_ADVERT)
    public void makeAdvert() {
        advertBody = AdvertBody.builder()
                .name(UUID.randomUUID().toString())
                .category(CATEGORY_AUTO)
                .condition(CONDITION_NEW)
                .city(CITY_MSC)
                .price(getRandomPrice())
                .description(UUID.randomUUID().toString())
                .build();
        Allure.step(LOG_MAKE_RANDOM_ADVERT + advertBody.toString());
    }

    // Создать рандомное объявление через api
    @Step(LOG_MAKE_RANDOM_ADVERT_WITH_API)
    @SneakyThrows
    public void makeNewAdvert(String userToken) {
        log.info(LOG_MAKE_RANDOM_ADVERT_WITH_API);
        HashMap<String, String> formParams = new HashMap<>();
        formParams.put(ADVERT_NAME, advertBody.getName());
        formParams.put(ADVERT_CATEGORY, advertBody.getCategory());
        formParams.put(ADVERT_CONDITION, advertBody.getCondition());
        formParams.put(ADVERT_CITY, advertBody.getCity());
        formParams.put(ADVERT_DESCRIPTION, advertBody.getDescription());
        formParams.put(ADVERT_PRICE, advertBody.getPrice().toString());
        response = httpManager.httpPost(URL_API_CREATE_LISTING, formParams, userToken);
        collectAdvertIds();
    }

    // Удалить объявление через api
    public void deleteAdvert(String userToken) {
        log.info(LOG_DELETE_ADVERT_WITH_API);
        if (!advertsIdList.isEmpty()) {
            log.info(LOG_ADVERT_LIST, advertsIdList);
            for (Integer advertId : advertsIdList) {
                httpManager.httpDelete(URL_API_LISTINGS, advertId, userToken);
            }
        } else {
            log.info(LOG_NO_ADVERTS_TO_DELETE);
        }
    }

    // Собрать id объявлений
    public void collectAdvertIds() {
        Integer advertId = response.jsonPath().getInt("id");

        if (advertId == null) {
            advertId = response.jsonPath().getInt("[0].id");
        }

        if (advertId != null) {
            advertsIdList.add(advertId);
        }
    }
}