package ma.enset.conferenceservice.exceptions;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class ConferenceNotFoundException
        extends RuntimeException {

    public ConferenceNotFoundException(String message) {
        super(message);
    }
}