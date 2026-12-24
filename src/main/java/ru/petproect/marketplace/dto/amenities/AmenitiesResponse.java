package ru.petproect.marketplace.dto.amenities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.petproect.marketplace.dto.game_categories.CategoriesResponse;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AmenitiesResponse {

    private Integer id;

    private String name;

    private CategoriesResponse categories;

    private String description;

    private BigDecimal price;
}
