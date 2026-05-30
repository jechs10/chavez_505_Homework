import java.util.ArrayList;
import java.util.List;

public class Postman {
    private String name;
    private DeliveryService deliveryService;

    public Postman(String name, DeliveryService deliveryService) {
        this.name            = name;
        this.deliveryService = deliveryService;
    }

    public String getName()                    { return name; }
    public DeliveryService getDeliveryService() { return deliveryService; }

    public double calculateTotalCost(List<DeliveryOrder> orders) {
        double total = 0;
        for (DeliveryOrder order : orders) {
            total += order.getTotalPrice();
        }
        return total;
    }

    public List<DeliveryOrder> filterExpressOrders(List<DeliveryOrder> orders) {
        List<DeliveryOrder> result = new ArrayList<>();
        for (DeliveryOrder order : orders) {
            if (order.isExpress()) {
                result.add(order);
            }
        }
        return result;
    }

    public boolean checkWeightLimit(List<DeliveryOrder> orders) {
        double totalWeight = 0;
        for (DeliveryOrder order : orders) {
            totalWeight += order.getWeightKg();
        }
        return totalWeight <= 40.0;
    }

    @Override
    public String toString() {
        return "Postman{name='" + name + "', service='" + deliveryService.getName() + "'}";
    }
}
