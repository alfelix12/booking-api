package it.cybsec.gestoreHotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String userEmail;
    private String userFirstName;
    private String userLastName;
    private String userPhoneNumber;
}
