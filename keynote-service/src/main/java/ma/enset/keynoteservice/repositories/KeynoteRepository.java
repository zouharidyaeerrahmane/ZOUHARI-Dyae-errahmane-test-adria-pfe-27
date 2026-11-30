package ma.enset.keynoteservice.repositories;

import ma.enset.keynoteservice.entities.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface KeynoteRepository
        extends JpaRepository<Keynote, Long> {
}