package ru.petproect.marketplace.entiry.service;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "game_categories_type")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GameCategoriesType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_type", nullable = false, unique = true, length = 50)
    private String nameType;

    @Column(length = 150, nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "categories_id", nullable = false)
    private GameCategories gameCategories;
}
