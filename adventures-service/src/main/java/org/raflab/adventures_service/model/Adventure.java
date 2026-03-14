package org.raflab.adventures_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Adventure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String difficultyLevel;

    private Double basePrice;

    @ManyToOne
    @JoinColumn (name = "category_id")
    private AdventureCategory category;

    @OneToMany(mappedBy = "adventure", cascade = CascadeType.ALL)
    private List<AdventureReview> adventureReviewsList;

    @OneToMany(mappedBy = "adventure", cascade = CascadeType.ALL)
    private List<TimeSlot> timeSlots;

    @OneToMany(mappedBy = "adventure", cascade = CascadeType.ALL)
    private List<GearRequirement> gearRequirements;

}
