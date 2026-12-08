package carrental.backend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * A record containing two Dates of type java.time.LocalDate.
 */ 
public record DateRange(LocalDate start, LocalDate end) {
    @Override
    public final String toString() {
        // formatting the dates in german format

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return String.format("%s bis %s", start().format(formatter), end().format(formatter));
    }
}
