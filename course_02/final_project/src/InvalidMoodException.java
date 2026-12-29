import java.time.LocalDate;
import java.time.LocalTime;

public class InvalidMoodException extends Exception {
    public LocalDate date;
    public LocalTime time;
    public InvalidMoodException(String message, LocalDate date, LocalTime time) {
        super(message);
        this.date = date;
        this.time = time;
    }
}
