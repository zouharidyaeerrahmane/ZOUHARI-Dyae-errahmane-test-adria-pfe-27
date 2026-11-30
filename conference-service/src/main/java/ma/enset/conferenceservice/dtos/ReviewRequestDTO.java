package ma.enset.conferenceservice.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class ReviewRequestDTO {

    @NotBlank
    private String text;

    @Min(1)
    @Max(5)
    private int stars;
}