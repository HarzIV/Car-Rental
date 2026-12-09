package carrental.ui.element;

import com.googlecode.lanterna.graphics.TextGraphics;

public class SeperatorLine extends Text {
    public SeperatorLine() {

    }

    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        int length = textGraphics.getSize().getColumns();
        
        setText("=".repeat(length));
        
        super.drawAt(textGraphics, 0, y, selected, maxStringLen);
    }
}
