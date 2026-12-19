package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.service.Amenities;
import ru.petproect.marketplace.entiry.service.GameCategories;

public interface AmenitiesRepository extends JpaRepository<Amenities, Integer> {
}
