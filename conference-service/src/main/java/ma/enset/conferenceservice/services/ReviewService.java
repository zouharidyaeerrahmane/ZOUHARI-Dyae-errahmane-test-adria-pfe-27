package ma.enset.conferenceservice.services;

import ma.enset.conferenceservice.dtos.ReviewRequestDTO;
import ma.enset.conferenceservice.dtos.ReviewResponseDTO;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface ReviewService {

    List<ReviewResponseDTO> getReviewsByConferenceId(
            Long conferenceId
    );

    ReviewResponseDTO getReviewById(Long id);

    ReviewResponseDTO saveReview(
            Long conferenceId,
            ReviewRequestDTO reviewRequestDTO
    );

    ReviewResponseDTO updateReview(
            Long id,
            ReviewRequestDTO reviewRequestDTO
    );

    void deleteReview(Long id);
}
