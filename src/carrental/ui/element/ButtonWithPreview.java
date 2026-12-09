package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

/**
 * A Button UI-Element with a preview. Can be selected and is highlighted on selection.
 */ 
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

    /**
      * Set the Preview of the Button
      * 
      * @param str The preview string
      * 
      * @return Returns the current instance
      */ 
    public ButtonWithPreview setPreview(String str) {
        preview = str;

        return this;
    }

    /**
      * @return Returns the current preview as a string
      */ 
    public String getPreview() {
        return preview;
    }


    /** 
     * Renders the button and the preview seperately
     * 
     * @see carrental.ui.element.Element#drawAt(com.googlecode.lanterna.graphics.TextGraphics, int, int, boolean, int)
     */
    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        maxStringLen = Math.max(maxStringLen, getText().length());

        // the main button
        super.drawAt(textGraphics, x, y, selected, maxStringLen);

        // the preview in gray
        textGraphics.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
        textGraphics.putString(x + maxStringLen + 4, y, getPreview());
        textGraphics.setForegroundColor(TextColor.ANSI.DEFAULT);
    }
}
