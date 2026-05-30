public abstract class MailItem {
    private String id;
    private String recipient;
    private double weightKg;

    public MailItem(String id, String recipient, double weightKg) {
        this.id        = id;
        this.recipient = recipient;
        this.weightKg  = weightKg;
    }

    public String getId()        { return id; }
    public String getRecipient() { return recipient; }
    public double getWeightKg()  { return weightKg; }

    public abstract double getBasePrice();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', recipient='" + recipient
                + "', weight=" + weightKg + "kg}";
    }
}
