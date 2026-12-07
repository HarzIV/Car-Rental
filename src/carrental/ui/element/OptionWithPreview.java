package carrental.ui.element;

public class OptionWithPreview extends Button {
    private String preview = "";

    public OptionWithPreview setText(String text) {
        super.setText(text);

        return this;
    }

    public OptionWithPreview setPreview(String str) {
        preview = str;

        return this;
    }

    public String getPreview() {
        return preview;
    }
}
