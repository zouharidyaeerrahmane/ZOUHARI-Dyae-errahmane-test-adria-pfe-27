package ma.enset.keynoteservice.web;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.enset.keynoteservice.dtos.KeynoteRequestDTO;
import ma.enset.keynoteservice.dtos.KeynoteResponseDTO;
import ma.enset.keynoteservice.services.KeynoteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@AllArgsConstructor
@RequestMapping("/keynotes")
public class KeynoteRestController {

    private final KeynoteService keynoteService;

    @GetMapping
    public List<KeynoteResponseDTO> getAllKeynotes() {
        return keynoteService.getAllKeynotes();
    }

    @GetMapping("/{id}")
    public KeynoteResponseDTO getKeynoteById(
            @PathVariable Long id) {

        return keynoteService.getKeynoteById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KeynoteResponseDTO saveKeynote(
            @Valid @RequestBody KeynoteRequestDTO keynoteRequestDTO) {

        return keynoteService.saveKeynote(keynoteRequestDTO);
    }

    @PutMapping("/{id}")
    public KeynoteResponseDTO updateKeynote(
            @PathVariable Long id,
            @Valid @RequestBody KeynoteRequestDTO keynoteRequestDTO) {

        return keynoteService.updateKeynote(id, keynoteRequestDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteKeynote(@PathVariable Long id) {

        keynoteService.deleteKeynote(id);
    }
}