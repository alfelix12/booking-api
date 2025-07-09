package it.cybsec.gestoreHotel.dto;

import it.cybsec.gestoreHotel.constants.RoomTypeEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomDTO {

    private Long id;
    private String roomNumber;
    private RoomTypeEnum roomType;
    private int roomCapacity;
    private BigDecimal roomPricePerNight;
    private String roomDescription;
    private boolean roomIsAvailable;
    private Long hotelId;
}
