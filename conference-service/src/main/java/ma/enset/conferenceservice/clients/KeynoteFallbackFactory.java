package ma.enset.conferenceservice.clients;

import feign.FeignException;
import ma.enset.conferenceservice.models.Keynote;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
public class KeynoteFallbackFactory
        implements FallbackFactory<KeynoteRestClient> {

    @Override
    public KeynoteRestClient create(Throwable cause) {

        boolean notFound = isNotFound(cause);

        return id -> {

            Keynote keynote = new Keynote();

            keynote.setId(id);

            if (notFound) {
                keynote.setFirstName("Not found");
                keynote.setStatus("NOT_FOUND");
            } else {
                keynote.setFirstName("Unavailable");
                keynote.setStatus("UNAVAILABLE");
            }

            return keynote;
        };
    }

    private boolean isNotFound(Throwable cause) {

        Throwable current = cause;

        while (current != null) {

            if (current instanceof FeignException exception
                    && exception.status() == 404) {

                return true;
            }

            current = current.getCause();
        }

        return false;
    }
}
