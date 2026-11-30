package ma.enset.keynoteservice;

import ma.enset.keynoteservice.entities.Keynote;
import ma.enset.keynoteservice.repositories.KeynoteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KeynoteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                KeynoteServiceApplication.class, args
        );
    }

    @Bean
    CommandLineRunner start(KeynoteRepository keynoteRepository) {

        return args -> {

            keynoteRepository.save(Keynote.builder()
                    .firstName("Hassan")
                    .lastName("Alami")
                    .email("dezy@gmail.com")
                    .function("Professor")
                    .build());

            keynoteRepository.save(Keynote.builder()
                    .firstName("Imane")
                    .lastName("Bennani")
                    .email("dyaeerrahmane@gmail.com")
                    .function("Software Engineer")
                    .build());

            keynoteRepository.save(Keynote.builder()
                    .firstName("Mohamed")
                    .lastName("Amrani")
                    .email("mohamed@gmail.com")
                    .function("Researcher")
                    .build());

            keynoteRepository.findAll().forEach(keynote -> {
                System.out.println(keynote.toString());
            });
        };
    }
}