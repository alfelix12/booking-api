package it.cybsec.gestoreHotel.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class BookingDTO {

    private Long id;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int numberOfGuests;

    private Long userId;  // riferimento all'utente
    private Long roomId;  // riferimento alla camera
}
