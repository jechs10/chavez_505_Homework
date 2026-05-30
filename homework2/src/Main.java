public class Main {

    public static void main(String[] args) {

        Pallet<StandardBox> standardPallet = new Pallet<>("Standard Pallet");
        standardPallet.addBox(new StandardBox(2, 3, 4));
        standardPallet.addBox(new StandardBox(1, 1, 5));
        standardPallet.addBox(new StandardBox(3, 3, 3));

        Pallet<FragileBox> fragilePallet = new Pallet<>("Fragile Pallet");
        fragilePallet.addBox(new FragileBox(1, 2, 3, "GLASS"));
        fragilePallet.addBox(new FragileBox(4, 1, 2, "CERAMIC"));

        Pallet<Box> universalPallet = new Pallet<>("Universal Pallet");

        System.out.println("=== printPalletInfo (? extends Box) ===");
        WarehouseUtils.printPalletInfo(standardPallet);
        System.out.println();
        WarehouseUtils.printPalletInfo(fragilePallet);

        System.out.println("\n=== loadFragileBoxes (? super FragileBox) ===");
        FragileBox[] newBoxes = {
            new FragileBox(2, 2, 2, "MIRROR"),
            new FragileBox(1, 3, 1, "CRYSTAL")
        };
        WarehouseUtils.loadFragileBoxes(fragilePallet, newBoxes);
        WarehouseUtils.loadFragileBoxes(universalPallet, newBoxes);
        System.out.println("fragilePallet after load: " + fragilePallet.size() + " boxes");
        System.out.println("universalPallet after load: " + universalPallet.size() + " boxes");

        System.out.println("\n=== calculateTotalVolume (? extends Box) ===");
        System.out.printf("Standard pallet total volume: %.2f%n",
                WarehouseUtils.calculateTotalVolume(standardPallet));
        System.out.printf("Fragile pallet total volume: %.2f%n",
                WarehouseUtils.calculateTotalVolume(fragilePallet));
        System.out.printf("Universal pallet total volume: %.2f%n",
                WarehouseUtils.calculateTotalVolume(universalPallet));

        System.out.println("\n=== transferBoxes (<T>, ? super T) ===");
        WarehouseUtils.transferBoxes(standardPallet, universalPallet);
        WarehouseUtils.transferBoxes(fragilePallet, universalPallet);
        System.out.println("universalPallet after transfers: " + universalPallet.size() + " boxes");
        System.out.printf("universalPallet total volume: %.2f%n",
                WarehouseUtils.calculateTotalVolume(universalPallet));

        System.out.println("\n=== findFirst ===");
        Box found = WarehouseUtils.findFirst(universalPallet, FragileBox.class);
        System.out.println("First FragileBox found: " + found);

        StandardBox foundStandard = WarehouseUtils.findFirst(universalPallet, StandardBox.class);
        System.out.println("First StandardBox found: " + foundStandard);

        System.out.println("\n=== sortByVolumeBubble (bonus) ===");
        System.out.println("Before sort:");
        WarehouseUtils.printPalletInfo(universalPallet);

        WarehouseUtils.sortByVolumeBubble(universalPallet);

        System.out.println("\nAfter sort (ascending by volume):");
        WarehouseUtils.printPalletInfo(universalPallet);
    }
}
