package ru.petproect.marketplace.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.petproect.marketplace.dto.amenities.AmenitiesResponse;
import ru.petproect.marketplace.dto.game_categories.CategoriesResponse;
import ru.petproect.marketplace.dto.game_categories.GameResponse;
import ru.petproect.marketplace.dto.mapper.AmenitiesMapper;
import ru.petproect.marketplace.dto.mapper.CategoriesMapper;
import ru.petproect.marketplace.dto.mapper.GameMapper;
import ru.petproect.marketplace.repository.AmenitiesRepository;
import ru.petproect.marketplace.repository.CategoriesRepository;
import ru.petproect.marketplace.repository.GameRepository;

import java.util.List;

@Service
@Transactional
public class AmenitiesService {

    private final AmenitiesRepository amenitiesRepository;

    private final GameRepository gameRepository;

    private final CategoriesRepository categoriesRepository;

    private final GameMapper gameMapper;

    private final CategoriesMapper categoriesMapper;

    private final AmenitiesMapper amenitiesMapper;

    @Autowired
    public AmenitiesService(AmenitiesRepository amenitiesRepository, GameRepository gameRepository, CategoriesRepository categoriesRepository, GameMapper gameMapper, CategoriesMapper categoriesMapper, AmenitiesMapper amenitiesMapper) {
        this.amenitiesRepository = amenitiesRepository;
        this.gameRepository = gameRepository;
        this.categoriesRepository = categoriesRepository;
        this.gameMapper = gameMapper;
        this.categoriesMapper = categoriesMapper;
        this.amenitiesMapper = amenitiesMapper;
    }

    public List<GameResponse> getAllGame() {
        var gameCategories = gameRepository.findAll().stream()
                .map(gameMapper::toDto)
                .toList();
        return gameCategories;
    }

    public List<CategoriesResponse> getAllCategoriesInGame(Integer gameCategoryId) {
        return categoriesRepository.findCategoriesByGameId(gameCategoryId).stream()
                .map(categoriesMapper::toDto)
                .toList();
    }

    public List<AmenitiesResponse> getAllAmenitiesInGameByCategories(Integer gameCategoryId) {
        return amenitiesRepository.findAllByCategoriesId(gameCategoryId).stream()
                .map(amenitiesMapper::toDto)
                .toList();
    }

}
