public class Parcel extends MailItem {
    private static final double PRICE_PER_KG = 12.0;
    private double volumeLiters;

    public Parcel(String id, String recipient, double weightKg, double volumeLiters) {
        super(id, recipient, weightKg);
        this.volumeLiters = volumeLiters;
    }

    public double getVolumeLiters() { return volumeLiters; }

    @Override
    public double getBasePrice() {
        return getWeightKg() * PRICE_PER_KG;
    }

    @Override
    public String toString() {
        return "Parcel{id='" + getId() + "', recipient='" + getRecipient()
                + "', weight=" + getWeightKg() + "kg, volume=" + volumeLiters
                + "L, basePrice=" + getBasePrice() + "}";
    }
}
