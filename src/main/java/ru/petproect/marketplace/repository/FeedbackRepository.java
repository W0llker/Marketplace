package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
}
