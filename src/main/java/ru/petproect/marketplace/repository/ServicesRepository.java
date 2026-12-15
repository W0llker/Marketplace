package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.service.Service;

public interface ServicesRepository extends JpaRepository<Service, Integer> {
}
