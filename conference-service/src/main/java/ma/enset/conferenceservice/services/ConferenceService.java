package ma.enset.conferenceservice.services;

import ma.enset.conferenceservice.dtos.ConferenceRequestDTO;
import ma.enset.conferenceservice.dtos.ConferenceResponseDTO;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface ConferenceService {

    List<ConferenceResponseDTO> getAllConferences();

    ConferenceResponseDTO getConferenceById(Long id);

    ConferenceResponseDTO saveConference(
            ConferenceRequestDTO conferenceRequestDTO
    );

    ConferenceResponseDTO updateConference(
            Long id,
            ConferenceRequestDTO conferenceRequestDTO
    );

    void deleteConference(Long id);
}