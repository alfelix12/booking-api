package it.cybsec.gestoreHotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int reviewRating; // Valutazione da 1 a 5

    @Column(length = 1000)
    private String reviewComment;

    @Column(name = "review_time", nullable = false)
    private LocalDate reviewTime;

    // L’utente che ha scritto la recensione
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // L’hotel a cui è riferita la recensione
    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;
}
