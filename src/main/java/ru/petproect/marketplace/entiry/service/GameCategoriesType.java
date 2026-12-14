package ru.petproect.marketplace.entiry.service;

import jakarta.persistence.*;

@Entity
@Table(name = "service_type")
public class GameCategoriesType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_type", nullable = false, unique = true, length = 50)
    private String nameType;

    @Column(length = 150, nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categories_id")
    private GameCategories gameCategories;
}
