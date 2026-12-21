package ru.petproect.marketplace.dto.amenities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.petproect.marketplace.dto.game_categories.CategoriesRequest;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AmenitiesRequest {

    private String name;

    private CategoriesRequest categories;

    private String description;

    private BigDecimal price;

}
