public class FragileBox extends Box {
    private String fragileLabel;

    public FragileBox(double width, double height, double depth, String fragileLabel) {
        super(width, height, depth);
        this.fragileLabel = fragileLabel;
    }

    public String getFragileLabel() { return fragileLabel; }

    @Override
    public String toString() {
        return "FragileBox{volume=" + String.format("%.2f", getVolume()) + ", label='" + fragileLabel + "'}";
    }
}
