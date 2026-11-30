package ma.enset.conferenceservice.services;

import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.dtos.ConferenceRequestDTO;
import ma.enset.conferenceservice.dtos.ConferenceResponseDTO;
import ma.enset.conferenceservice.entities.Conference;
import ma.enset.conferenceservice.exceptions.ConferenceNotFoundException;
import ma.enset.conferenceservice.mappers.ConferenceMapper;
import ma.enset.conferenceservice.repositories.ConferenceRepository;
import org.springframework.beans.BeanUtils;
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
public class ConferenceServiceImpl implements ConferenceService {

    private final ConferenceRepository conferenceRepository;
    private final ConferenceMapper conferenceMapper;

    @Override
    public List<ConferenceResponseDTO> getAllConferences() {

        return conferenceRepository.findAll()
                .stream()
                .map(conferenceMapper::fromConference)
                .toList();
    }

    @Override
    public ConferenceResponseDTO getConferenceById(Long id) {

        Conference conference = conferenceRepository
                .findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found with id: " + id
                        )
                );

        return conferenceMapper.fromConference(conference);
    }

    @Override
    public ConferenceResponseDTO saveConference(
            ConferenceRequestDTO conferenceRequestDTO) {

        Conference conference = conferenceMapper
                .fromConferenceRequestDTO(
                        conferenceRequestDTO
                );

        conference.setScore(0.0);

        Conference savedConference =
                conferenceRepository.save(conference);

        return conferenceMapper.fromConference(
                savedConference
        );
    }

    @Override
    public ConferenceResponseDTO updateConference(
            Long id,
            ConferenceRequestDTO conferenceRequestDTO) {

        Conference conference = conferenceRepository
                .findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found with id: " + id
                        )
                );

        BeanUtils.copyProperties(
                conferenceRequestDTO, conference
        );

        Conference updatedConference =
                conferenceRepository.save(conference);

        return conferenceMapper.fromConference(
                updatedConference
        );
    }

    @Override
    public void deleteConference(Long id) {

        Conference conference = conferenceRepository
                .findById(id)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found with id: " + id
                        )
                );

        conferenceRepository.delete(conference);
    }
}
