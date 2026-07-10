package pojo;

import lombok.Getter;

@Getter
public class UserResponseBody {
    private User user;
    public AccessToken access_token;

    @Getter
    public static class User {
        private Integer id;
        private String name;
        private String email;
        private String avatar;
        private Boolean admin;
    }

    @Getter
    public static class AccessToken {
        public String access_token;
    }
}