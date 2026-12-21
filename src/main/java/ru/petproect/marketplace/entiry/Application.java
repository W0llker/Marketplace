package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import lombok.*;
import ru.petproect.marketplace.entiry.service.Categories;
import ru.petproect.marketplace.entiry.user.Account;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "applications")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "application_id")
    private Account applicationId;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ApplicationType type;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "application_categories",
            joinColumns = @JoinColumn(name = "application_id"),
            inverseJoinColumns = @JoinColumn(name = "categories-id"))
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Categories> categories;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @Column(length = 255)
    private String comment;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Account manager;

    @Column(nullable = false)
    private LocalDateTime created;

}
