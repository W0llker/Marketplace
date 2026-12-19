package ru.petproect.marketplace.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.petproect.marketplace.dto.game_categories.GameCategoriesResponse;
import ru.petproect.marketplace.entiry.service.GameCategories;
import ru.petproect.marketplace.service.AmenitiesService;

import java.util.List;

@RestController
@RequestMapping("/amenities")
public class AmenitiesController {

    @Autowired
    private AmenitiesService amenitiesService;

    @GetMapping
    public List<GameCategoriesResponse> getAllGameCategories() {
        var allCategories = amenitiesService.getAllGameCategories();
        return allCategories;
    }
}
