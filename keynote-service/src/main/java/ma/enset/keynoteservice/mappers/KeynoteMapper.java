package ma.enset.keynoteservice.mappers;

import ma.enset.keynoteservice.dtos.KeynoteRequestDTO;
import ma.enset.keynoteservice.dtos.KeynoteResponseDTO;
import ma.enset.keynoteservice.entities.Keynote;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
public class KeynoteMapper {

    public Keynote fromKeynoteRequestDTO(
            KeynoteRequestDTO keynoteRequestDTO) {

        Keynote keynote = new Keynote();

        BeanUtils.copyProperties(keynoteRequestDTO, keynote);

        return keynote;
    }

    public KeynoteResponseDTO fromKeynote(Keynote keynote) {

        KeynoteResponseDTO keynoteResponseDTO =
                new KeynoteResponseDTO();

        BeanUtils.copyProperties(keynote, keynoteResponseDTO);

        return keynoteResponseDTO;
    }
}