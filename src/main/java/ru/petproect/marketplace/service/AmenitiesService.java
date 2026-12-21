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

    @Autowired
    private AmenitiesRepository amenitiesRepository;

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private CategoriesRepository categoriesRepository;

    @Autowired
    private GameMapper gameMapper;

    @Autowired
    private CategoriesMapper categoriesMapper;

    @Autowired
    private AmenitiesMapper amenitiesMapper;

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
