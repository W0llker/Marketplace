package ru.petproect.marketplace.entiry.service;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "game_categories")
public class GameCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_category", unique = true, nullable = false, length = 50)
    private String nameCategory;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "gameCategories")
    private Set<GameCategoriesType> service;
}
