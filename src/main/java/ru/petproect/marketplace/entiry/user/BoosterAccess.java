package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.service.GameCategories;
import ru.petproect.marketplace.entiry.service.GameCategoriesType;

@Entity
@Table(name = "booster_access")
public class BoosterAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booster_id")
    private Booster booster;

    @ManyToOne
    @JoinColumn(name = "categories_id")
    private GameCategories categories;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private GameCategoriesType type;

}
