package ma.enset.conferenceservice.web;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.enset.conferenceservice.dtos.ConferenceRequestDTO;
import ma.enset.conferenceservice.dtos.ConferenceResponseDTO;
import ma.enset.conferenceservice.services.ConferenceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@AllArgsConstructor
@RequestMapping("/conferences")
public class ConferenceRestController {

    private final ConferenceService conferenceService;

    @GetMapping
    public List<ConferenceResponseDTO> getAllConferences() {
        return conferenceService.getAllConferences();
    }

    @GetMapping("/{id}")
    public ConferenceResponseDTO getConferenceById(
            @PathVariable Long id) {

        return conferenceService.getConferenceById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConferenceResponseDTO saveConference(
            @Valid @RequestBody ConferenceRequestDTO dto) {

        return conferenceService.saveConference(dto);
    }

    @PutMapping("/{id}")
    public ConferenceResponseDTO updateConference(
            @PathVariable Long id,
            @Valid @RequestBody ConferenceRequestDTO dto) {

        return conferenceService.updateConference(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConference(@PathVariable Long id) {
        conferenceService.deleteConference(id);
    }
}