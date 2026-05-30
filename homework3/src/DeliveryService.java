import java.util.ArrayList;
import java.util.List;

public class DeliveryService {
    private String name;
    private List<DeliveryOrder> activeOrders;

    public DeliveryService(String name) {
        this.name         = name;
        this.activeOrders = new ArrayList<>();
    }

    public String getName() { return name; }

    public DeliveryOrder createOrder(MailItem item, DeliveryType type) {
        DeliveryOrder order = new DeliveryOrder(item, type);
        activeOrders.add(order);
        return order;
    }

    public List<DeliveryOrder> getActiveOrders() {
        return activeOrders;
    }

    public void cancelOrder(DeliveryOrder order) {
        activeOrders.remove(order);
    }

    @Override
    public String toString() {
        return "DeliveryService{name='" + name + "', activeOrders=" + activeOrders.size() + "}";
    }
}
