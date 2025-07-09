package it.cybsec.gestoreHotel.model;

import it.cybsec.gestoreHotel.constants.RoomTypeEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomTypeEnum roomType;

    @Column(nullable = false)
    private int roomCapacity;

    @Column(nullable = false)
    private BigDecimal roomPricePerNight;

    private String roomDescription;

    private boolean roomIsAvailable;

    // Ogni camera appartiene a un hotel
    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    // Una camera può avere più prenotazioni
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private Set<Booking> bookings;
}