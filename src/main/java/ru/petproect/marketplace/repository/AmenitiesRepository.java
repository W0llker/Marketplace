package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.service.Amenities;

import java.util.List;

public interface AmenitiesRepository extends JpaRepository<Amenities, Integer> {
    List<Amenities> findAllByCategoriesId(Integer categoriesId);
}
