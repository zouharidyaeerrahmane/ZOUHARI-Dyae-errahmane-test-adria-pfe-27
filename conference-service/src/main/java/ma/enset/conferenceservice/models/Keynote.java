package ma.enset.conferenceservice.models;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Data
@NoArgsConstructor
public class Keynote {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String function;

    private String status = "AVAILABLE";
}
