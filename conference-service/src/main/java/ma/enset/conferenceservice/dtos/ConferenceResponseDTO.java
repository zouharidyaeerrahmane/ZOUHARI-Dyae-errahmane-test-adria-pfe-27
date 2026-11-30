package ma.enset.conferenceservice.dtos;

import lombok.Data;
import ma.enset.conferenceservice.enums.ConferenceType;

import java.time.LocalDate;
import java.util.List;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class ConferenceResponseDTO {

    private Long id;
    private String title;
    private ConferenceType type;
    private LocalDate date;
    private int duration;
    private int numberOfRegistrants;
    private double score;
    private Long keynoteId;

    private List<ReviewResponseDTO> reviews;
}
