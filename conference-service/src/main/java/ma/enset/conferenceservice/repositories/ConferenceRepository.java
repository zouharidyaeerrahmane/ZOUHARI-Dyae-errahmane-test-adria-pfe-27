package ma.enset.conferenceservice.repositories;

import ma.enset.conferenceservice.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface ConferenceRepository
        extends JpaRepository<Conference, Long> {
}
