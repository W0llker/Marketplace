package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.user.BoosterAccess;

public interface BoosterAccessRepository extends JpaRepository<BoosterAccess, Integer> {
}
