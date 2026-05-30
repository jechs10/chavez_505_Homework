public class DeliveryOrder {
    private MailItem item;
    private DeliveryType deliveryType;

    public DeliveryOrder(MailItem item, DeliveryType deliveryType) {
        this.item         = item;
        this.deliveryType = deliveryType;
    }

    public MailItem getItem()              { return item; }
    public DeliveryType getDeliveryType()  { return deliveryType; }

    public double getTotalPrice() {
        return item.getBasePrice() * deliveryType.getMultiplier();
    }

    public double getWeightKg() {
        return item.getWeightKg();
    }

    public boolean isExpress() {
        return deliveryType == DeliveryType.EXPRESS || deliveryType == DeliveryType.PRIORITY;
    }

    @Override
    public String toString() {
        return "DeliveryOrder{item=" + item + ", delivery=" + deliveryType
                + ", totalPrice=" + String.format("%.2f", getTotalPrice()) + "}";
    }
}
