package ma.enset.conferenceservice.web;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.dtos.ReviewRequestDTO;
import ma.enset.conferenceservice.dtos.ReviewResponseDTO;
import ma.enset.conferenceservice.services.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@AllArgsConstructor
public class ReviewRestController {

    private final ReviewService reviewService;

    @GetMapping("/conferences/{conferenceId}/reviews")
    public List<ReviewResponseDTO> getReviewsByConferenceId(
            @PathVariable Long conferenceId) {

        return reviewService
                .getReviewsByConferenceId(conferenceId);
    }

    @GetMapping("/reviews/{id}")
    public ReviewResponseDTO getReviewById(
            @PathVariable Long id) {

        return reviewService.getReviewById(id);
    }

    @PostMapping("/conferences/{conferenceId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponseDTO saveReview(
            @PathVariable Long conferenceId,
            @Valid @RequestBody ReviewRequestDTO dto) {

        return reviewService.saveReview(conferenceId, dto);
    }

    @PutMapping("/reviews/{id}")
    public ReviewResponseDTO updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequestDTO dto) {

        return reviewService.updateReview(id, dto);
    }

    @DeleteMapping("/reviews/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
    }
}