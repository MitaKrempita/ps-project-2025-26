package domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddOnItemModel {
    int id;
    int bookingId;
    String serviceName;
    double price;
}
