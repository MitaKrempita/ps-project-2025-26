package infrastructure.persistance;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Table(name = "guests")
@Entity
@Getter
@Setter
public class GuestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "first_name") private String firstName;
    @Column(name = "last_name")private String lastName;
    @Column(unique = true) private String email;
    @Column(unique = true) private String telefon;
}
