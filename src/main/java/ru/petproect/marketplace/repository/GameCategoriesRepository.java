package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.petproect.marketplace.entiry.service.GameCategories;
@Repository
public interface GameCategoriesRepository extends JpaRepository<GameCategories, Integer> {
}
