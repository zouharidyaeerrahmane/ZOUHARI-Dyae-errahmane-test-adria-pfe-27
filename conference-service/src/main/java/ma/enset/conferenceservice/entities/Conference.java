package ma.enset.conferenceservice.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.conferenceservice.enums.ConferenceType;
import ma.enset.conferenceservice.models.Keynote;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private ConferenceType type;

    private LocalDate date;

    private int duration;

    private int numberOfRegistrants;

    private double score;

    private Long keynoteId;

    @Transient
    private Keynote keynote;

    @OneToMany(
            mappedBy = "conference",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<Review> reviews = new ArrayList<>();
}