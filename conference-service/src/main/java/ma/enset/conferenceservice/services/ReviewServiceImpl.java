package ma.enset.conferenceservice.services;

import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.dtos.ReviewRequestDTO;
import ma.enset.conferenceservice.dtos.ReviewResponseDTO;
import ma.enset.conferenceservice.entities.Conference;
import ma.enset.conferenceservice.entities.Review;
import ma.enset.conferenceservice.exceptions.ConferenceNotFoundException;
import ma.enset.conferenceservice.exceptions.ReviewNotFoundException;
import ma.enset.conferenceservice.mappers.ReviewMapper;
import ma.enset.conferenceservice.repositories.ConferenceRepository;
import ma.enset.conferenceservice.repositories.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Service
@Transactional
@AllArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ConferenceRepository conferenceRepository;
    private final ReviewMapper reviewMapper;

    @Override
    public List<ReviewResponseDTO> getReviewsByConferenceId(
            Long conferenceId) {

        if (!conferenceRepository.existsById(conferenceId)) {
            throw new ConferenceNotFoundException(
                    "Conference not found with id: " + conferenceId
            );
        }

        return reviewRepository
                .findByConferenceId(conferenceId)
                .stream()
                .map(reviewMapper::fromReview)
                .toList();
    }

    @Override
    public ReviewResponseDTO getReviewById(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id: " + id
                        )
                );

        return reviewMapper.fromReview(review);
    }

    @Override
    public ReviewResponseDTO saveReview(
            Long conferenceId,
            ReviewRequestDTO reviewRequestDTO) {

        validateStars(reviewRequestDTO.getStars());

        Conference conference = conferenceRepository
                .findById(conferenceId)
                .orElseThrow(() ->
                        new ConferenceNotFoundException(
                                "Conference not found with id: "
                                        + conferenceId
                        )
                );

        Review review = reviewMapper
                .fromReviewRequestDTO(reviewRequestDTO);

        review.setDate(LocalDate.now());
        review.setConference(conference);

        Review savedReview = reviewRepository.save(review);

        conference.getReviews().add(savedReview);

        updateConferenceScore(conference);

        return reviewMapper.fromReview(savedReview);
    }

    @Override
    public ReviewResponseDTO updateReview(
            Long id,
            ReviewRequestDTO reviewRequestDTO) {

        validateStars(reviewRequestDTO.getStars());

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id: " + id
                        )
                );

        review.setText(reviewRequestDTO.getText());
        review.setStars(reviewRequestDTO.getStars());

        Review updatedReview = reviewRepository.save(review);

        updateConferenceScore(review.getConference());

        return reviewMapper.fromReview(updatedReview);
    }

    @Override
    public void deleteReview(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ReviewNotFoundException(
                                "Review not found with id: " + id
                        )
                );

        Conference conference = review.getConference();

        conference.getReviews().remove(review);

        updateConferenceScore(conference);
    }

    private void updateConferenceScore(Conference conference) {

        double score = conference.getReviews()
                .stream()
                .mapToInt(Review::getStars)
                .average()
                .orElse(0.0);

        conference.setScore(score);

        conferenceRepository.save(conference);
    }

    private void validateStars(int stars) {

        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException(
                    "Stars must be between 1 and 5"
            );
        }
    }
}