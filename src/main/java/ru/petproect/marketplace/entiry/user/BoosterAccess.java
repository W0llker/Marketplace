package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.petproect.marketplace.entiry.service.GameCategoriesType;

@Entity
@Table(name = "booster_access", uniqueConstraints =
@UniqueConstraint(columnNames = {"booster_id", "type_id"}))
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoosterAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booster_id", nullable = false)
    private Account booster;

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private GameCategoriesType type;

}
