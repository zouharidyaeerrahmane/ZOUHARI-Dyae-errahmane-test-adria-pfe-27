package ma.enset.conferenceservice.dtos;

import lombok.Data;

import java.time.LocalDate;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class ReviewResponseDTO {

    private Long id;
    private LocalDate date;
    private String text;
    private int stars;
    private Long conferenceId;
}
