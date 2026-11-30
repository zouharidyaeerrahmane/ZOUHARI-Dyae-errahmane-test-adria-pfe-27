package ma.enset.conferenceservice.clients;

import ma.enset.conferenceservice.models.Keynote;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@FeignClient(
        name = "keynote-service",
        fallbackFactory = KeynoteFallbackFactory.class
)
public interface KeynoteRestClient {

    @GetMapping("/keynotes/{id}")
    Keynote findKeynoteById(@PathVariable("id") Long id);
}