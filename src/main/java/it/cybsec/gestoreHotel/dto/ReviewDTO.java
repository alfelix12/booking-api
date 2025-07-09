package it.cybsec.gestoreHotel.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class ReviewDTO {

    private Long id;
    private int reviewRating;
    private String reviewComment;
    private LocalDate reviewTime;

    private Long userId;  // riferimento all'utente
    private Long hotelId; // riferimento all'hotel
}
