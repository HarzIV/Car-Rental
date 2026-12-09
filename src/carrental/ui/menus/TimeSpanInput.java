package carrental.ui.menus;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Locale;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.DateRange;

/**
 * Contains get() to get a time span selection screen in a calendar. 
 * Independent of the other UI-Element classes.
 */ 
public class TimeSpanInput {
    /**
      * The main method for selecting the date range.
      * @param screen  The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @param unavailableDays  An array containing excluded days. Give {@code null} an array of size 0 to not
      *                         exclude days.
      * @param allowSelectingUnavailableDays
      * @return Returns a date range of type DateRange.
      */
    private static DateRange selectDateRange(Screen screen, LocalDate[] unavailableDays, boolean allowSelectingUnavailableDays) throws IOException {
        LocalDate[] shownUnavailableDays = unavailableDays;
        
        if (unavailableDays == null || allowSelectingUnavailableDays) {
            unavailableDays = new LocalDate[0];
        }

        // first possible date is today
        LocalDate selectedDate = LocalDate.now();
        LocalDate startDate = null;

        selectedDate = getNextAvailable(selectedDate, shownUnavailableDays, KeyType.ArrowRight);

        while (true) {
            // drawing the calendar
            drawCalendar(screen, selectedDate, startDate, shownUnavailableDays);

            KeyStroke key = screen.readInput();

            if (key == null) {
                continue;
            }

            KeyType type = key.getKeyType();

            LocalDate oldSelectedDate = selectedDate.plusDays(0);

            // selecting the date with arrow keys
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
                        // confirm first date
                        startDate = selectedDate;

                        // second date must be greater or equal
                        selectedDate = startDate.plusDays(0);

                    } else if (selectedDate.isAfter(startDate) || selectedDate.isEqual(startDate)) {
                        // confirm second date
                        return new DateRange(startDate, selectedDate);
                    }
                    break;

                case Escape:
                    if (startDate != null) {
                        startDate = null;
                        break;
                    } 
                case EOF:
                    return null;

                default:
                    break;
            }

            // prevents selecting past days
            if (selectedDate != null &&
                !selectedDate.isAfter(LocalDate.now().minusDays(1))) {

                selectedDate = oldSelectedDate;
            }

            // prevents selecting unavailable days
            else if (startDate == null &&
                Arrays.asList(unavailableDays).contains(selectedDate)) {

                LocalDate next = getNextAvailable(selectedDate, unavailableDays, key.getKeyType());

                if (next != null) {
                    selectedDate = next;
                }
                else {
                    selectedDate = oldSelectedDate;
                }
            }

            // prevent selecting a second date smaller than the start date
            else if (startDate != null &&
                selectedDate.isBefore(startDate)) {

                selectedDate = startDate.plusDays(0);
            }

            // check if the span includes unavailable days
            else if (startDate != null) {
                for (LocalDate current = startDate.plusDays(0);
                    !current.isAfter(selectedDate);
                    current = current.plusDays(1)) {
                    if (Arrays.asList(unavailableDays).contains(current)) {
                        selectedDate = oldSelectedDate;
                    }
                }
            }
        }
    }

    /**
      * Get the next possible date for the key input. 
      * @param current  The current date the cursor is on
      * @param unavailableDays  An array containing excluded days. Give {@code null} an array of size 0 to not
      *                         exclude days.
      * @param input  The keyboard input
      * @return Returns the next possible day. If theres none, it returns null.
      */
    private static LocalDate getNextAvailable(LocalDate current, LocalDate[] unavailableDays, KeyType input) {
        if (current.isBefore(LocalDate.now())) {
            return null;
        }

        // search the next possible day
        while (Arrays.asList(unavailableDays).contains(current)) {
            switch (input) {
                case ArrowLeft -> current = current.minusDays(1);
                case ArrowRight -> current = current.plusDays(1);
                case ArrowUp -> current = current.minusWeeks(1);
                case ArrowDown -> current = current.plusWeeks(1);
            }

            if (current.isBefore(LocalDate.now())) {
                return null;
            }
        }

        return current;
    }

    /**
      * Drawing the calendar.
      * @param screen       The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @param selectedDate The currently selected date of type java.time.LocalDate.
      * @param startDate    The first selected date. Pass {@code null}, if no date is already selected.
      * @param unavailableDays  An array containing excluded days. Give {@code null} an array of size 0 to not
      *                         exclude days.
      */
    private static void drawCalendar(Screen screen, LocalDate selectedDate, LocalDate startDate, LocalDate[] unavailableDays) throws IOException {
        if (unavailableDays == null) {
            unavailableDays = new LocalDate[0];
        }

        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        YearMonth month = YearMonth.from(selectedDate);

        final int paddingX = 2;
        final int paddingY = 0;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // title
        String title = month.getMonth().getDisplayName(TextStyle.FULL, Locale.GERMAN) + " " + month.getYear();
        g.enableModifiers(SGR.BOLD);
        g.putString(paddingX, paddingY, title);
        g.disableModifiers(SGR.BOLD);

        if (startDate == null) {
            g.putString(paddingX, paddingY + 1, "Wählen Sie den ersten Tag aus");
        } else {
            g.putString(paddingX, paddingY + 1, "Wählen Sie den letzten Tag aus");
        }

        // weekday headers
        String[] weekdays = {
            "Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"
        };

        // draw the weekday headers
        for (int i = 0; i < 7; i++) {
            g.setForegroundColor(TextColor.ANSI.YELLOW);
            g.putString(paddingX + i * 4, paddingY + 3, weekdays[i]);
        }

        LocalDate firstDay = month.atDay(1);

        // Monday = 0, Sunday = 6
        int offset = firstDay.getDayOfWeek().getValue() - 1;
        int daysInMonth = month.lengthOfMonth();

        // drawing a month page
        for (int day = 1; day <= daysInMonth; day++) {
            // calculate x and y position of the day in the calendar
            LocalDate date = month.atDay(day);

            int position = offset + day - 1;

            int col = position % 7;
            int row = position / 7;

            int x = paddingX + col * 4;
            int y = paddingY + 4 + row;

            String label = String.format("%02d", day);

            if (date.equals(selectedDate)) {
                // current selection
                g.setForegroundColor(TextColor.ANSI.BLACK);
                g.setBackgroundColor(TextColor.ANSI.GREEN);
                g.putString(x, y, "[" + label + "]");
                g.setBackgroundColor(TextColor.ANSI.DEFAULT);

            } 
            else if (date.equals(startDate)) {
                // confirmed start date
                g.setForegroundColor(TextColor.ANSI.GREEN);
                g.putString(x, y, "[" + label + "]");

            } 
            else if (startDate != null &&
                       date.isAfter(startDate) &&
                       date.isBefore(selectedDate)) {

                // dates inside the selected range
                g.setForegroundColor(TextColor.ANSI.CYAN);
                g.putString(x, y, " " + label + " ");

            } 
            else if (date.isBefore(LocalDate.now())) {
                // dates before today
                g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                g.putString(x, y, " " + label + " ");
            } 
            else if (Arrays.asList(unavailableDays).contains(date)) {
                // unavailable days
                g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                g.putString(x, y, " " + label + " ");
            } 
            else {
                // all other dates
                g.setForegroundColor(TextColor.ANSI.WHITE);
                g.putString(x, y, " " + label + " ");
            }
        }

        // information below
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

    /**
      * Select a date range. Returns when user is done selecting.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @return Returns either the date range of type DateRange, or {@code null}, if an exception 
      *         occurs or the menu is closed with Escape or EOF.
      */
    public static DateRange get(Screen screen) {
        try {
            return selectDateRange(screen, new LocalDate[0], false);
        }
        catch (Exception e) {
            return null;
        }
    }

    /**
      * Select a date range. Returns when user is done selecting.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @param unavailableDays  An array containing excluded days. Give {@code null} an array of size 0 to not
      *                         exclude days.
      * @return Returns either the date range of type DateRange, or {@code null}, if an exception 
      *         occurs or the menu is closed with Escape or EOF.
      */
    public static DateRange get(Screen screen, LocalDate[] unavailableDays) {
        try {
            return selectDateRange(screen, unavailableDays, false);
        }
        catch (Exception e) {
            return null;
        }
    }

    /**
      * Select a date range. Returns when user is done selecting.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @param unavailableDays  An array containing excluded days. Give {@code null} an array of size 0 to not
      *                         exclude days.
      * @param allowSelectingUnavailableDays
      * @return Returns either the date range of type DateRange, or {@code null}, if an exception 
      *         occurs or the menu is closed with Escape or EOF.
      */
    public static DateRange get(Screen screen, LocalDate[] unavailableDays, boolean allowSelectingUnavailableDays) {
        try {
            return selectDateRange(screen, unavailableDays, allowSelectingUnavailableDays);
        }
        catch (Exception e) {
            return null;
        }
    }
}
