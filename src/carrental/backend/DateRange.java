package carrental.backend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public record DateRange(LocalDate start, LocalDate end) {
    @Override
    public final String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return String.format("%s bis %s", start().format(formatter), end().format(formatter));
    }
}
