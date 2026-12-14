package ru.petproect.marketplace.entiry.service;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "service")
public class Services {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_services", nullable = false, unique = true, length = 50)
    private String nameServices;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categories_id")
    private GameCategories gameCategories;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    private GameCategoriesType serviceType;

    @Column(name = "descriptions_service")
    private String descriptionServices;

    @Column(nullable = false)
    private BigDecimal price;
}