public class StandardBox extends Box {
    public StandardBox(double width, double height, double depth) {
        super(width, height, depth);
    }

    @Override
    public String toString() {
        return "StandardBox{volume=" + String.format("%.2f", getVolume()) + "}";
    }
}
