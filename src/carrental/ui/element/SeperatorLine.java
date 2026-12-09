package carrental.ui.element;

import com.googlecode.lanterna.graphics.TextGraphics;

public class SeperatorLine extends Text {
    public SeperatorLine() {

    }

    /**    
     * Draws a line out of '=' over the terminal screen
     * 
     * @see carrental.ui.element.Element#drawAt(com.googlecode.lanterna.graphics.TextGraphics, int, int, boolean, int)
     */
    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        int length = textGraphics.getSize().getColumns();
        
        setText("=".repeat(length));
        
        super.drawAt(textGraphics, 0, y, selected, maxStringLen);
    }
}
