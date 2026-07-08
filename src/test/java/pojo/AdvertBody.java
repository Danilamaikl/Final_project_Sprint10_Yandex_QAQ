package pojo;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor(force = true)
@Getter
@Setter
@Builder(toBuilder = true)
@ToString
public class AdvertBody {
    private Integer id;
    private String name;
    private String category;
    private String condition;
    private String city;
    private String description;
    private Integer price;
    private Integer owner;
    private String updatedAt;
    private String createdAt;
    private String img1;
    private String img2;
    private String img3;
    private Boolean isFavorite;
}