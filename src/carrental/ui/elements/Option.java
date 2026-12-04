package carrental.ui.elements;

public class Option extends UIElement {
    private String text;

    public Option(String text) {
        this.text = text;
        setSelectable(true);
    } 

    public Option() {
        setSelectable(true);
    }

    public Option setText(String text) {
        this.text = text;

        return this;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        if (text == null) {
            return "";
        }

        return text;
    }
}
