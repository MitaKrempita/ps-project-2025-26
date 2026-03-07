package domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BookingModel {

    private int id;
    private int unitId;
    private int guestId;
    private int policyId;
    private Date startDate;
    private Date endDate;
    private double totalPrice;
    private String status;
}
