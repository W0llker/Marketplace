package ru.petproect.marketplace.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.petproect.marketplace.dto.amenities.AmenitiesResponse;
import ru.petproect.marketplace.dto.game_categories.CategoriesResponse;
import ru.petproect.marketplace.dto.game_categories.GameResponse;
import ru.petproect.marketplace.service.AmenitiesService;

import java.util.List;

@RestController
@RequestMapping("/amenities")
public class AmenitiesController {

    @Autowired
    private AmenitiesService amenitiesService;

    @GetMapping
    public ResponseEntity<List<GameResponse>> getAllGame() {
        return ResponseEntity.ok(amenitiesService.getAllGame());
    }

    @GetMapping("/game/{idGame}")
    public ResponseEntity<List<CategoriesResponse>> getGameCategories(@PathVariable Integer idGame) {
        if (idGame == null)
            return ResponseEntity.badRequest().build();


        return ResponseEntity.ok(amenitiesService.getAllCategoriesInGame(idGame));
    }

    @GetMapping("/game/{idGame}/categories/{idCategories}")
    public ResponseEntity<List<AmenitiesResponse>> getAllAmenitiesByCategory(@PathVariable Integer idGame,
                                                                             @PathVariable Integer idCategories) {
        if (idGame == null || idCategories == null)
            return ResponseEntity.badRequest().build();


        return ResponseEntity.ok(amenitiesService.getAllAmenitiesInGameByCategories(idCategories));
    }
}
