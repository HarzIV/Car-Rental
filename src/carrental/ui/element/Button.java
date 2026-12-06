package carrental.ui.element;

public class Button extends Element {
    public Button setText(String text) {
        if (text != null) {
            this.text = text;
        }

        return this;
    }
}
