package ru.petproect.marketplace.entiry.service;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "amenities")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Amenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_services", nullable = false, unique = true, length = 50)
    private String nameServices;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id", nullable = false)
    private GameCategoriesType typeId;

    @Column(name = "descriptions")
    private String description;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal price;
}