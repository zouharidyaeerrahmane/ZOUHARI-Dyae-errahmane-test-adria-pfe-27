package ma.enset.keynoteservice.services;

import lombok.AllArgsConstructor;
import ma.enset.keynoteservice.dtos.KeynoteRequestDTO;
import ma.enset.keynoteservice.dtos.KeynoteResponseDTO;
import ma.enset.keynoteservice.entities.Keynote;
import ma.enset.keynoteservice.exceptions.KeynoteNotFoundException;
import ma.enset.keynoteservice.mappers.KeynoteMapper;
import ma.enset.keynoteservice.repositories.KeynoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Service
@Transactional
@AllArgsConstructor
public class KeynoteServiceImpl implements KeynoteService {

    private final KeynoteRepository keynoteRepository;
    private final KeynoteMapper keynoteMapper;

    @Override
    public List<KeynoteResponseDTO> getAllKeynotes() {

        return keynoteRepository.findAll()
                .stream()
                .map(keynoteMapper::fromKeynote)
                .toList();
    }

    @Override
    public KeynoteResponseDTO getKeynoteById(Long id) {

        Keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() ->
                        new KeynoteNotFoundException(
                                "Keynote not found with id: " + id
                        )
                );

        return keynoteMapper.fromKeynote(keynote);
    }

    @Override
    public KeynoteResponseDTO saveKeynote(
            KeynoteRequestDTO keynoteRequestDTO) {

        Keynote keynote = keynoteMapper
                .fromKeynoteRequestDTO(keynoteRequestDTO);

        Keynote savedKeynote = keynoteRepository.save(keynote);

        return keynoteMapper.fromKeynote(savedKeynote);
    }

    @Override
    public KeynoteResponseDTO updateKeynote(
            Long id, KeynoteRequestDTO keynoteRequestDTO) {

        Keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() ->
                        new KeynoteNotFoundException(
                                "Keynote not found with id: " + id
                        )
                );

        keynote.setFirstName(keynoteRequestDTO.getFirstName());
        keynote.setLastName(keynoteRequestDTO.getLastName());
        keynote.setEmail(keynoteRequestDTO.getEmail());
        keynote.setFunction(keynoteRequestDTO.getFunction());

        Keynote updatedKeynote = keynoteRepository.save(keynote);

        return keynoteMapper.fromKeynote(updatedKeynote);
    }

    @Override
    public void deleteKeynote(Long id) {

        Keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() ->
                        new KeynoteNotFoundException(
                                "Keynote not found with id: " + id
                        )
                );

        keynoteRepository.delete(keynote);
    }
}