public class Letter extends MailItem {
    private static final double PRICE_PER_KG = 5.0;
    private String content;

    public Letter(String id, String recipient, double weightKg, String content) {
        super(id, recipient, weightKg);
        this.content = content;
    }

    public String getContent() { return content; }

    @Override
    public double getBasePrice() {
        return getWeightKg() * PRICE_PER_KG;
    }

    @Override
    public String toString() {
        return "Letter{id='" + getId() + "', recipient='" + getRecipient()
                + "', weight=" + getWeightKg() + "kg, basePrice=" + getBasePrice() + "}";
    }
}
