package domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuestModel {
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String telefon;
}
