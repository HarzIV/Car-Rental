package carrental.ui.menus;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Optional;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.DateRange;

public class TimeSpanInput {
    private static DateRange selectDateRange(Screen screen) throws IOException {
        LocalDate selectedDate = LocalDate.now();
        LocalDate startDate = null;

        while (true) {
            drawCalendar(screen, selectedDate, startDate);

            KeyStroke key = screen.readInput();

            if (key == null) {
                continue;
            }

            KeyType type = key.getKeyType();

            switch (type) {
                case ArrowLeft:
                    selectedDate = selectedDate.minusDays(1);
                    break;

                case ArrowRight:
                    selectedDate = selectedDate.plusDays(1);
                    break;

                case ArrowUp:
                    selectedDate = selectedDate.minusWeeks(1);
                    break;

                case ArrowDown:
                    selectedDate = selectedDate.plusWeeks(1);
                    break;

                case Enter:
                    if (startDate == null) {
                        // Confirm first date
                        startDate = selectedDate;

                        // Second date must be greater
                        selectedDate = startDate.plusDays(1);

                    } else if (selectedDate.isAfter(startDate)) {
                        // Confirm second date
                        return new DateRange(startDate, selectedDate);
                    }
                    break;

                case Escape:
                    return null;

                default:
                    break;
            }

            if (selectedDate != null &&
                !selectedDate.isAfter(LocalDate.now().minusDays(1))) {

                selectedDate = LocalDate.now();    
            }

            // Prevent selecting a second date <= start date
            if (startDate != null &&
                !selectedDate.isAfter(startDate)) {

                selectedDate = startDate.plusDays(1);
            }
        }
    }

    private static void drawCalendar(Screen screen, LocalDate selectedDate, LocalDate startDate) throws IOException {
        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        YearMonth month = YearMonth.from(selectedDate);

        int paddingX = 2;
        int paddingY = 0;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // Title
        String title = month.getMonth().getDisplayName(TextStyle.FULL, Locale.GERMAN) + " " + month.getYear();

        //g.setForegroundColor(TextColor.ANSI.CYAN);
        g.enableModifiers(SGR.BOLD);
        g.putString(paddingX, paddingY, title);
        g.disableModifiers(SGR.BOLD);

        if (startDate == null) {
            g.putString(paddingX, paddingY + 1, "Wählen Sie den ersten Tag aus");
        } else {
            g.putString(paddingX, paddingY + 1, "Wählen Sie den letzten Tag aus");
        }

        // Weekday headers
        String[] weekdays = {
            "Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"
        };

        for (int i = 0; i < 7; i++) {
            g.setForegroundColor(TextColor.ANSI.YELLOW);
            g.putString(paddingX + i * 4, paddingY + 3, weekdays[i]);
        }

        LocalDate firstDay = month.atDay(1);

        // Monday = 0, Sunday = 6
        int offset = firstDay.getDayOfWeek().getValue() - 1;
        int daysInMonth = month.lengthOfMonth();

        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = month.atDay(day);

            int position = offset + day - 1;

            int col = position % 7;
            int row = position / 7;

            int x = paddingX + col * 4;
            int y = paddingY + 4 + row;

            String label = String.format("%02d", day);

            if (date.equals(selectedDate)) {
                // Current selection
                g.setForegroundColor(TextColor.ANSI.BLACK);
                g.setBackgroundColor(TextColor.ANSI.GREEN);
                g.putString(x, y, "[" + label + "]");
                g.setBackgroundColor(TextColor.ANSI.DEFAULT);

            } 
            else if (date.equals(startDate)) {
                // Confirmed start date
                g.setForegroundColor(TextColor.ANSI.GREEN);
                g.putString(x, y, "[" + label + "]");

            } 
            else if (startDate != null &&
                       date.isAfter(startDate) &&
                       date.isBefore(selectedDate)) {

                // Dates inside the selected range
                g.setForegroundColor(TextColor.ANSI.CYAN);
                g.putString(x, y, " " + label + " ");

            } 
            else if (date.isBefore(LocalDate.now())) {
                // Dates before today
                g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                g.putString(x, y, " " + label + " ");
            } 
            else {
                g.setForegroundColor(TextColor.ANSI.WHITE);
                g.putString(x, y, " " + label + " ");
            }
        }

        // Bottom
        g.setForegroundColor(TextColor.ANSI.YELLOW);
        g.putString(paddingX, paddingY + 11, "Pfeiltasten: Navigieren");
        g.putString(paddingX, paddingY + 12, "Enter: Bestätigen  ESC: Zurück");

        if (startDate != null) {
            g.setForegroundColor(TextColor.ANSI.GREEN);
            g.putString(paddingX, paddingY + 14, "Start: " + startDate.format(formatter));
        }

        g.setForegroundColor(TextColor.ANSI.WHITE);
        if (startDate == null) {
            g.putString(paddingX, paddingY + 15, "Auswahl: " + selectedDate.format(formatter));
        }
        else {
            g.putString(paddingX, paddingY + 15, "Ende: " + selectedDate.format(formatter));
        }

        screen.refresh();
    }

    public static DateRange select(Screen screen) {
        try {
            return selectDateRange(screen);
        }
        catch (Exception e) {
            return null;
        }
    }
}
