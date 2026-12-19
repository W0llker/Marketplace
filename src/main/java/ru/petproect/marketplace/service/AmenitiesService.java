package ru.petproect.marketplace.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesRequest;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesResponse;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesTypeResponse;
import ru.petproect.marketplace.dto.mapper.GameCategoriesMapper;
import ru.petproect.marketplace.dto.mapper.GameCategoriesTypeMapper;
import ru.petproect.marketplace.entiry.service.Amenities;
import ru.petproect.marketplace.repository.AmenitiesRepository;
import ru.petproect.marketplace.repository.GameCategoriesRepository;

import java.util.List;

@Service
@Transactional
public class AmenitiesService {

    @Autowired
    private AmenitiesRepository amenitiesRepository;

    @Autowired
    private GameCategoriesRepository gameCategoriesRepository;

    @Autowired
    private GameCategoriesMapper gameCategoriesMapper;

    @Autowired
    private GameCategoriesTypeMapper gameCategoriesTypeMapper;

    public List<GameCategoriesResponse> getAllGameCategories() {
        var gameCategories = gameCategoriesRepository.findAll().stream()
                .map(gameCategoriesMapper::toDto)
                .toList();
        return gameCategories;
    }

    public List<GameCategoriesTypeResponse> getAllTypeCategoriesInGame(Integer gameCategoryId) {
        return null;
    }

}
