package ma.enset.keynoteservice.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class KeynoteRequestDTO {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String function;
}
