package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.user.User;

@Entity
@Table(name = "feedbacks")
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer stars;

    @Column(nullable = false, length = 300)
    private String feedback;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
