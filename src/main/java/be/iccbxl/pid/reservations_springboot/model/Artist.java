package be.iccbxl.pid.reservations_springboot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "artists")
public class Artist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
       @NotBlank(message = "Ce champ ne doit pas être vide.")
    @Size(min = 2, max = 60, message = "Entre 2 et 60 caractères.")
    private String firstname;

    @NotBlank(message = "Ce champ ne doit pas être vide.")
    @Size(min = 2, max = 60, message = "Entre 2 et 60 caractères.")
    private String lastname;

    @Override
    public String toString() {
        return firstname + " " + lastname;
    }
}