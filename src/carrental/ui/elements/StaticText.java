package carrental.ui.elements;

public class StaticText extends UIElement {
    private String text;

    public StaticText(String text) {
        this.text = text;
        setSelectable(false);
    } 

    public StaticText() {
        setSelectable(false);
    }

    public StaticText setText(String text) {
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
