package ma.enset.conferenceservice.mappers;

import ma.enset.conferenceservice.dtos.ReviewRequestDTO;
import ma.enset.conferenceservice.dtos.ReviewResponseDTO;
import ma.enset.conferenceservice.entities.Review;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
public class ReviewMapper {

    public Review fromReviewRequestDTO(
            ReviewRequestDTO reviewRequestDTO) {

        Review review = new Review();

        BeanUtils.copyProperties(
                reviewRequestDTO, review
        );

        return review;
    }

    public ReviewResponseDTO fromReview(Review review) {

        ReviewResponseDTO reviewResponseDTO =
                new ReviewResponseDTO();

        BeanUtils.copyProperties(
                review, reviewResponseDTO
        );

        reviewResponseDTO.setConferenceId(
                review.getConference().getId()
        );

        return reviewResponseDTO;
    }
}