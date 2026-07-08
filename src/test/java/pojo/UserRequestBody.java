package pojo;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor(force = true)
@Getter
@Setter
@Builder(toBuilder = true)
@ToString
public class UserRequestBody {
    private String email;
    private String password;
    private String enterPassword;
}