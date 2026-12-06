package carrental.ui.element;

import com.googlecode.lanterna.SGR;

public class Title extends Text {
    public Title() {
        super();
        setStyle(SGR.BOLD);
    }
}
