package ma.enset.keynoteservice.dtos;

import lombok.Data;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
public class KeynoteResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String function;
}
