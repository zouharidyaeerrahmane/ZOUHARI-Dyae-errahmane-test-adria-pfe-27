package ma.enset.keynoteservice.services;

import ma.enset.keynoteservice.dtos.KeynoteRequestDTO;
import ma.enset.keynoteservice.dtos.KeynoteResponseDTO;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/

public interface KeynoteService {

    List<KeynoteResponseDTO> getAllKeynotes();

    KeynoteResponseDTO getKeynoteById(Long id);

    KeynoteResponseDTO saveKeynote(
            KeynoteRequestDTO keynoteRequestDTO
    );

    KeynoteResponseDTO updateKeynote(
            Long id, KeynoteRequestDTO keynoteRequestDTO
    );

    void deleteKeynote(Long id);
}