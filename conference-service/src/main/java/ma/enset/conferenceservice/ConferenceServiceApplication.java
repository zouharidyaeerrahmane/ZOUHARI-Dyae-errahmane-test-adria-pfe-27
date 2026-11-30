package ma.enset.conferenceservice;

import ma.enset.conferenceservice.entities.Conference;
import ma.enset.conferenceservice.entities.Review;
import ma.enset.conferenceservice.enums.ConferenceType;
import ma.enset.conferenceservice.repositories.ConferenceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
@EnableFeignClients
public class ConferenceServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                ConferenceServiceApplication.class, args
        );
    }

    @Bean
    CommandLineRunner start(
            ConferenceRepository conferenceRepository) {

        return args -> {

            Conference c1 = Conference.builder()
                    .title("Distributed Systems")
                    .type(ConferenceType.ACADEMIC)
                    .date(LocalDate.of(2026, 12, 10))
                    .duration(90)
                    .numberOfRegistrants(150)
                    .keynoteId(1L)
                    .build();

            Conference c2 = Conference.builder()
                    .title("Artificial Intelligence")
                    .type(ConferenceType.ACADEMIC)
                    .date(LocalDate.of(2026, 12, 15))
                    .duration(120)
                    .numberOfRegistrants(200)
                    .keynoteId(2L)
                    .build();

            Conference c3 = Conference.builder()
                    .title("Digital Transformation")
                    .type(ConferenceType.COMMERCIAL)
                    .date(LocalDate.of(2026, 12, 20))
                    .duration(60)
                    .numberOfRegistrants(100)
                    .keynoteId(3L)
                    .build();

            addReview(c1, "Excellent conference", 5);
            addReview(c1, "Very interesting", 4);

            addReview(c2, "Great presentation", 5);
            addReview(c2, "Good content", 4);

            addReview(c3, "Useful conference", 3);
            addReview(c3, "Good organization", 4);

            conferenceRepository.save(c1);
            conferenceRepository.save(c2);
            conferenceRepository.save(c3);

            conferenceRepository.findAll()
                    .forEach(conference ->
                            System.out.println(
                                    conference.getTitle()
                                            + " - Score: "
                                            + conference.getScore()
                            )
                    );
        };
    }

    private void addReview(
            Conference conference,
            String text,
            int stars) {

        Review review = Review.builder()
                .date(LocalDate.now())
                .text(text)
                .stars(stars)
                .conference(conference)
                .build();

        conference.getReviews().add(review);

        double score = conference.getReviews()
                .stream()
                .mapToInt(Review::getStars)
                .average()
                .orElse(0.0);

        conference.setScore(score);
    }
}