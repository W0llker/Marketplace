package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.dto.game_categories.CategoriesResponse;
import ru.petproect.marketplace.entiry.service.Categories;

import java.util.List;

public interface CategoriesRepository extends JpaRepository<Categories, Integer> {
    List<Categories> findCategoriesByGameId(Integer gameId);
}
