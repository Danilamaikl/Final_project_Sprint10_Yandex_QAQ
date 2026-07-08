package constants;

public class Hosts {
    public static final String HOMEPAGE_URL = "https://qa-desk.education-services.ru";
    public static final String URL_REGISTRATION_PAGE = String.format("%s/regiatration", HOMEPAGE_URL);
    public static final String URL_LOGIN_PAGE = String.format("%s/login", HOMEPAGE_URL);
    public static final String URL_API_ENDPOINT = "/api";
    public static final String URL_API_USER_REGISTRATION = String.format("%s/signup", URL_API_ENDPOINT);
    public static final String URL_API_USER_LOGIN = String.format("%s/signin", URL_API_ENDPOINT);
    public static final String URL_API_CREATE_LISTING = String.format("%s/create-listing", URL_API_ENDPOINT);
    public static final String URL_API_LISTINGS = String.format("%s/listings", URL_API_ENDPOINT);
}