package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.user.User;

public interface ServicesRepository extends JpaRepository<User, Integer> {
}
