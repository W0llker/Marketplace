package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.repository.EntityGraph;
import ru.petproect.marketplace.entiry.service.Amenities;
import ru.petproect.marketplace.entiry.user.Account;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "create_order", nullable = false)
    private LocalDateTime createOrder;

    @Enumerated(EnumType.STRING)
    @Column(length = 30, nullable = false)
    private StatusOrder status;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Account user;

    @ManyToOne
    @JoinColumn(name = "booster_id")
    private Account booster;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Account manager;

    @ManyToOne
    @JoinColumn(name = "amenities_id", nullable = false)
    private Amenities amenities;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "order")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Feedback feedback;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal price;
}
