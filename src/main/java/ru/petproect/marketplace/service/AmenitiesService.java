package ru.petproect.marketplace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.petproect.marketplace.repository.AmenitiesRepository;

@Service
public class AmenitiesService {
    @Autowired
    private AmenitiesRepository amenitiesRepository;

}
