package ma.enset.conferenceservice.dtos;

import jakarta.validation.constraints.*;
import lombok.Data;
import ma.enset.conferenceservice.enums.ConferenceType;

import java.time.LocalDate;
/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class ConferenceRequestDTO {

    @NotBlank
    private String title;

    @NotNull
    private ConferenceType type;

    @NotNull
    private LocalDate date;

    @Positive
    private int duration;

    @PositiveOrZero
    private int numberOfRegistrants;

    @NotNull
    @Positive
    private Long keynoteId;
}
