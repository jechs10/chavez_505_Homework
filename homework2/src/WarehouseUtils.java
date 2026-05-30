import java.util.List;

public class WarehouseUtils {

    public static void printPalletInfo(Pallet<? extends Box> pallet) {
        System.out.println("Pallet: " + pallet.getLabel());
        for (Box box : pallet.getBoxes()) {
            System.out.println("  Class: " + box.getClass().getSimpleName()
                    + " | Volume: " + String.format("%.2f", box.getVolume()));
        }
    }

    public static void loadFragileBoxes(Pallet<? super FragileBox> pallet, FragileBox[] boxes) {
        for (FragileBox box : boxes) {
            pallet.addBox(box);
        }
    }

    public static double calculateTotalVolume(Pallet<? extends Box> pallet) {
        double total = 0;
        for (Box box : pallet.getBoxes()) {
            total += box.getVolume();
        }
        return total;
    }

    public static <T extends Box> void transferBoxes(Pallet<T> source, Pallet<? super T> destination) {
        for (T box : source.getBoxes()) {
            destination.addBox(box);
        }
    }

    public static <T extends Box> T findFirst(Pallet<? extends Box> pallet, Class<T> clazz) {
        for (Box box : pallet.getBoxes()) {
            if (clazz.isInstance(box)) {
                return clazz.cast(box);
            }
        }
        return null;
    }

    public static void sortByVolumeBubble(Pallet<? extends Box> pallet) {
        List<? extends Box> boxes = pallet.getBoxes();
        int n = boxes.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (boxes.get(j).getVolume() > boxes.get(j + 1).getVolume()) {
                    Box temp = boxes.get(j);
                    ((List<Box>) boxes).set(j, boxes.get(j + 1));
                    ((List<Box>) boxes).set(j + 1, temp);
                }
            }
        }
    }
}
