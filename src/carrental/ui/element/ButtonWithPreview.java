package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class ButtonWithPreview extends Button {
    private String preview = "";

    @Override 
    public ButtonWithPreview setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public ButtonWithPreview setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public ButtonWithPreview setId(int id) {
        super.setId(id);

        return this;
    }

    public ButtonWithPreview setPreview(String str) {
        preview = str;

        return this;
    }

    public String getPreview() {
        return preview;
    }

    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        maxStringLen = Math.max(maxStringLen, getText().length());

        super.drawAt(textGraphics, x, y, selected, maxStringLen);

        textGraphics.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
        textGraphics.putString(x + maxStringLen + 4, y, getPreview());
        textGraphics.setForegroundColor(TextColor.ANSI.DEFAULT);
    }
}
