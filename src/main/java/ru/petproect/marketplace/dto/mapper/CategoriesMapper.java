package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.game_categories.CategoriesRequest;
import ru.petproect.marketplace.dto.game_categories.CategoriesResponse;
import ru.petproect.marketplace.entiry.service.Categories;

@Mapper(componentModel = "spring")
public interface CategoriesMapper extends BasicMapper<Categories, CategoriesRequest, CategoriesResponse> {

}
