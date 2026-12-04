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

    public void set(String text) {
        this.text = text;
    }

    public String get() {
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
