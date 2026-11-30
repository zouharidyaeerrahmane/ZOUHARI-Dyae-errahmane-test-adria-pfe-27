package ma.enset.keynoteservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(KeynoteNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleException(
            KeynoteNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", exception.getMessage()));
    }
}