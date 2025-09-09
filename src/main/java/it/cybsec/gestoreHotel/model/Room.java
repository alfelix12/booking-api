package it.cybsec.gestoreHotel.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data                 // genera getter, setter, toString, equals, hashCode
@NoArgsConstructor    // genera costruttore vuoto
@AllArgsConstructor   // genera costruttore con tutti i campi
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;
    private String type;
    private Double price;
}
