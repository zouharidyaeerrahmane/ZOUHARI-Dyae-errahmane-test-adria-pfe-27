package ma.enset.conferenceservice.services;

import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.clients.KeynoteRestClient;
import ma.enset.conferenceservice.dtos.ConferenceRequestDTO;
import ma.enset.conferenceservice.dtos.ConferenceResponseDTO;
import ma.enset.conferenceservice.entities.Conference;
import ma.enset.conferenceservice.exceptions.ConferenceNotFoundException;
import ma.enset.conferenceservice.mappers.ConferenceMapper;
import ma.enset.conferenceservice.models.Keynote;
import ma.enset.conferenceservice.repositories.ConferenceRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Service
@Transactional
@AllArgsConstructor
public class ConferenceServiceImpl implements ConferenceService {

    private final ConferenceRepository conferenceRepository;
    private final ConferenceMapper conferenceMapper;
    private final KeynoteRestClient keynoteRestClient;

    @Override
    public List<ConferenceResponseDTO> getAllConferences() {

        return conferenceRepository.findAll()
                .stream()
                .map(this::enrichConference)
                .toList();
    }

    @Override
    public ConferenceResponseDTO getConferenceById(Long id) {

        Conference conference = findConference(id);

        return enrichConference(conference);
    }

    @Override
    public ConferenceResponseDTO saveConference(
            ConferenceRequestDTO conferenceRequestDTO) {

        Keynote keynote = validateKeynote(
                conferenceRequestDTO.getKeynoteId()
        );

        Conference conference = conferenceMapper
                .fromConferenceRequestDTO(conferenceRequestDTO);

        conference.setScore(0.0);

        Conference savedConference =
                conferenceRepository.save(conference);

        savedConference.setKeynote(keynote);

        return conferenceMapper.fromConference(savedConference);
    }

    @Override
    public ConferenceResponseDTO updateConference(
            Long id,
            ConferenceRequestDTO conferenceRequestDTO) {

        Conference conference = findConference(id);

        Keynote keynote = validateKeynote(
                conferenceRequestDTO.getKeynoteId()
        );

        BeanUtils.copyProperties(
                conferenceRequestDTO, conference
        );

        Conference updatedConference =
                conferenceRepository.save(conference);

        updatedConference.setKeynote(keynote);

        return conferenceMapper.fromConference(updatedConference);
    }

    @Override
    public void deleteConference(Long id) {

        Conference conference = findConference(id);

        conferenceRepository.delete(conference);
    }

    private Conference findConference(Long id) {

        return conferenceRepository.findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found with id: " + id
                        )
                );
    }

    private ConferenceResponseDTO enrichConference(
            Conference conference) {

        Keynote keynote = keynoteRestClient.findKeynoteById(
                conference.getKeynoteId()
        );

        conference.setKeynote(keynote);

        return conferenceMapper.fromConference(conference);
    }

    private Keynote validateKeynote(Long keynoteId) {

        Keynote keynote =
                keynoteRestClient.findKeynoteById(keynoteId);

        if (keynote == null
                || "NOT_FOUND".equals(keynote.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Keynote not found with id: " + keynoteId
            );
        }

        if (!"AVAILABLE".equals(keynote.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Keynote Service is unavailable"
            );
        }

        return keynote;
    }
}