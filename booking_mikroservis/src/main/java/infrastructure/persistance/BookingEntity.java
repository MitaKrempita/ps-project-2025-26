package infrastructure.persistance;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Table(name = "bookings")
@Entity
@Getter
@Setter
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private int unitId;

    @Column(name = "guest_id")
    private int guestId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "guest_id", insertable = false, updatable = false)
    private GuestEntity guest;

    @Column(name = "policy_id")
    private Integer policyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", insertable = false, updatable = false)
    private CancellationPolicyEntity policy;

    private Date startDate;
    private Date endDate;
    private double totalPrice;
    private String status;
}
