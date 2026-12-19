package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesRequest;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesResponse;
import ru.petproect.marketplace.entiry.service.GameCategories;

@Mapper(componentModel = "spring")
public interface GameCategoriesMapper extends BasicMapper<GameCategories, GameCategoriesRequest, GameCategoriesResponse> {
}
