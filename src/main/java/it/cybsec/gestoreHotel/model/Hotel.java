package it.cybsec.gestoreHotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String hotelName;

    private String hotelDescription;

    private String hotelAddress;

    private String hotelCity;

    private String hotelPhoneNumber;

    private String hotelEmail;

    // Un hotel ha un manager (utente con ruolo GESTORE)
    @ManyToOne
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;

    // Un hotel ha molte camere
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL)
    private Set<Room> rooms;

    // Un hotel può avere molte recensioni
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL)
    private Set<Review> reviews;
}
