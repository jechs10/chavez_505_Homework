import java.util.ArrayList;
import java.util.List;

public class Pallet<T extends Box> {
    private List<T> boxes;
    private String label;

    public Pallet(String label) {
        this.label = label;
        this.boxes = new ArrayList<>();
    }

    public void addBox(T box) {
        boxes.add(box);
    }

    public List<T> getBoxes() {
        return boxes;
    }

    public String getLabel() {
        return label;
    }

    public int size() {
        return boxes.size();
    }

    @Override
    public String toString() {
        return "Pallet{label='" + label + "', boxes=" + boxes.size() + "}";
    }
}
