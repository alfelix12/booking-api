package it.cybsec.gestoreHotel.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HotelDTO {

    private Long id;
    private String hotelName;
    private String hotelDescription;
    private String hotelAddress;
    private String hotelCity;
    private String hotelPhoneNumber;
    private String hotelEmail;

    private Long managerId;
}
