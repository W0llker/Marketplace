package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.user.Booster;

public interface BoosterRepository extends JpaRepository<Booster, Integer> {
}
