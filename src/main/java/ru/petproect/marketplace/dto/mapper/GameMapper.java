package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.game_categories.GameRequest;
import ru.petproect.marketplace.dto.game_categories.GameResponse;
import ru.petproect.marketplace.entiry.service.Game;

@Mapper(componentModel = "spring")
public interface GameMapper extends BasicMapper<Game, GameRequest, GameResponse> {
}
