package it.cybsec.gestoreHotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "users")
@Data //genera getter e setter in automatico
@NoArgsConstructor //genera un costruttore vuoto
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "keycloak_id", unique = true, nullable = false)
    private String keycloakId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String userEmail;

    @Column(name = "first_name")
    private String userFirstName;

    @Column(name = "last_name")
    private String userLastName;

    @Column(name = "phone_number")
    private String userPhoneNumber;

    // Un utente può avere molte prenotazioni
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<Booking> bookings;

    // Un utente può scrivere molte recensioni
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<Review> reviews;

    // Un utente può gestire più hotel (se è manager)
    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL)
    private Set<Hotel> managedHotels;
}
