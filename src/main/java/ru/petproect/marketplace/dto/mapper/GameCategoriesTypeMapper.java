package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesRequest;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesTypeRequest;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesTypeResponse;
import ru.petproect.marketplace.entiry.service.GameCategoriesType;

@Mapper(componentModel = "spring")
public interface GameCategoriesTypeMapper extends BasicMapper<GameCategoriesType, GameCategoriesTypeRequest, GameCategoriesTypeResponse> {

}
