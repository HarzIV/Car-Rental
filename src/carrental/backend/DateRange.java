package carrental.backend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * A record containing two Dates of type java.time.LocalDate.
 */ 
public record DateRange(LocalDate start, LocalDate end) {
    /**
     * @return Returns the days between start and end
     */
    public long dayCount() {
        if (start == null || end == null) return 0;

        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    @Override
    public final String toString() {
        // formatting the dates in german format

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return String.format("%s bis %s", start().format(formatter), end().format(formatter));
    }
}
