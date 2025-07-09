package it.cybsec.gestoreHotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;

    @Column(name = "check_out_date", nullable = false)
    private LocalDate checkOutDate;

    @Column(nullable = false)
    private int numberOfGuests;

    // Prenotazione fatta da un utente
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Camera prenotata
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
}