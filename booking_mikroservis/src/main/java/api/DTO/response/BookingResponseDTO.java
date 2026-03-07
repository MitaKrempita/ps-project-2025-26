package api.DTO.response;

import lombok.Getter;

import java.util.Date;

@Getter
public class BookingResponseDTO {
    private final int id;
    private final int unitId;
    private final int guestId;
    private final int policyId;
    private final Date startDate;
    private final Date endDate;
    private final double totalPrice;
    private final String status;

    public BookingResponseDTO(int id, int unitId, int guestId, int policyId,
                              Date startDate, Date endDate, double totalPrice, String status) {
        this.id = id;
        this.unitId = unitId;
        this.guestId = guestId;
        this.policyId = policyId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }
}
