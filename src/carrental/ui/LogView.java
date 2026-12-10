package carrental.ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.json.CarRepository;
import carrental.controller.MenuAction;

public class LogView {

    /**
     * @param screen Screen object
     * @return Desired MenuAction
     * @throws IOException
     */
    public static MenuAction show(Screen screen) throws IOException {
        TextGraphics tg = screen.newTextGraphics();

        String logText = CarRepository.getBookingActivityLog();

        int offset = 0;

        // Main loop to draw options
        while (true) {
            TerminalSize size = screen.doResizeIfNecessary();
            if (size == null) {
                size = screen.getTerminalSize();
            }

            int maxWidth = size.getColumns() - 2;
            int headerRows = 2;
            int visibleRows = size.getRows() - headerRows - 1;

            List<String> lines = wrap(logText, maxWidth);

            int maxOffset = Math.max(0, lines.size() - visibleRows);
            offset = Math.max(0, Math.min(offset, maxOffset));

            screen.clear();
            tg.putString(1, 0, "Buchungslog");

            // draw calculated wrapped text
            for (int i = 0; i < visibleRows && offset + i < lines.size(); i++) {
                tg.putString(1, headerRows + i, lines.get(offset + i));
            }

            tg.putString(1, size.getRows() - 1,
                    "↑/↓ scrollen, PgUp/PgDn blättern, Esc zurück  (" + (offset + 1) + "/" + (maxOffset + 1) + ")");
            screen.refresh();

            // handle input
            KeyStroke key = screen.readInput();
            if (key == null) continue;

            switch (key.getKeyType()) {
                case ArrowUp -> offset--;
                case ArrowDown -> offset++;
                case PageUp -> offset -= visibleRows;
                case PageDown -> offset += visibleRows;
                case Home -> offset = 0;
                case End -> offset = maxOffset;
                case Escape, EOF -> { return MenuAction.BACK; }
                default -> { }
            }
        }
    }

    private static List<String> wrap(String text, int maxWidth) {
        List<String> result = new ArrayList<>();

        for (String line : text.split("\\R")) {
            while (line.length() > maxWidth) {
                int cut = line.lastIndexOf(' ', maxWidth);
                if (cut <= 0) cut = maxWidth;
                result.add(line.substring(0, cut));
                line = line.substring(cut).stripLeading();
            }
            result.add(line);
        }

        return result;
    }
}