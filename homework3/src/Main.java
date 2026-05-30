import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        DeliveryService service = new DeliveryService("CityPost");

        Letter  l1 = new Letter ("L001", "Alice",   0.2, "Birthday card");
        Letter  l2 = new Letter ("L002", "Bob",     0.5, "Contract docs");
        Letter  l3 = new Letter ("L003", "Carol",   0.3, "Invoice");
        Parcel  p1 = new Parcel ("P001", "Dave",    3.0, 10.0);
        Parcel  p2 = new Parcel ("P002", "Eve",    15.0, 40.0);
        Parcel  p3 = new Parcel ("P003", "Frank",   8.0, 25.0);
        Parcel  p4 = new Parcel ("P004", "Grace",  20.0, 60.0);

        DeliveryOrder o1 = service.createOrder(l1, DeliveryType.STANDARD);
        DeliveryOrder o2 = service.createOrder(l2, DeliveryType.EXPRESS);
        DeliveryOrder o3 = service.createOrder(l3, DeliveryType.PRIORITY);
        DeliveryOrder o4 = service.createOrder(p1, DeliveryType.STANDARD);
        DeliveryOrder o5 = service.createOrder(p2, DeliveryType.EXPRESS);
        DeliveryOrder o6 = service.createOrder(p3, DeliveryType.PRIORITY);
        DeliveryOrder o7 = service.createOrder(p4, DeliveryType.STANDARD);

        Postman postman = new Postman("Ivan", service);

        List<DeliveryOrder> allOrders = service.getActiveOrders();

        System.out.println("=== All orders ===");
        for (DeliveryOrder o : allOrders) {
            System.out.println("  " + o);
        }

        System.out.println("\n=== Method #1: calculateTotalCost ===");
        double totalCost = postman.calculateTotalCost(allOrders);
        System.out.printf("Total cost of all orders: %.2f%n", totalCost);

        System.out.println("\n=== Method #2: filterExpressOrders (no Stream API) ===");
        List<DeliveryOrder> expressOrders = postman.filterExpressOrders(allOrders);
        System.out.println("Express/Priority orders found: " + expressOrders.size());
        for (DeliveryOrder o : expressOrders) {
            System.out.println("  " + o);
        }

        System.out.println("\n=== Method #3: checkWeightLimit ===");

        List<DeliveryOrder> lightBatch = new ArrayList<>();
        lightBatch.add(o1);
        lightBatch.add(o2);
        lightBatch.add(o4);

        double lightWeight = 0;
        for (DeliveryOrder o : lightBatch) lightWeight += o.getWeightKg();
        System.out.printf("Light batch total weight: %.1f kg -> withinLimit: %b%n",
                lightWeight, postman.checkWeightLimit(lightBatch));

        List<DeliveryOrder> heavyBatch = new ArrayList<>();
        heavyBatch.add(o5);
        heavyBatch.add(o6);
        heavyBatch.add(o7);

        double heavyWeight = 0;
        for (DeliveryOrder o : heavyBatch) heavyWeight += o.getWeightKg();
        System.out.printf("Heavy batch total weight: %.1f kg -> withinLimit: %b%n",
                heavyWeight, postman.checkWeightLimit(heavyBatch));
    }
}
