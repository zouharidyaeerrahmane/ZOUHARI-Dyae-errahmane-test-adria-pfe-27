package ma.enset.conferenceservice.mappers;

import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.dtos.ConferenceRequestDTO;
import ma.enset.conferenceservice.dtos.ConferenceResponseDTO;
import ma.enset.conferenceservice.entities.Conference;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@AllArgsConstructor
public class ConferenceMapper {

    private final ReviewMapper reviewMapper;

    public Conference fromConferenceRequestDTO(
            ConferenceRequestDTO conferenceRequestDTO) {

        Conference conference = new Conference();

        BeanUtils.copyProperties(
                conferenceRequestDTO, conference
        );

        return conference;
    }

    public ConferenceResponseDTO fromConference(
            Conference conference) {

        ConferenceResponseDTO conferenceResponseDTO =
                new ConferenceResponseDTO();

        BeanUtils.copyProperties(
                conference,
                conferenceResponseDTO,
                "reviews"
        );

        conferenceResponseDTO.setReviews(
                conference.getReviews()
                        .stream()
                        .map(reviewMapper::fromReview)
                        .toList()
        );

        return conferenceResponseDTO;
    }
}
