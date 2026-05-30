public enum DeliveryType {
    STANDARD("Standard", 1.0, 7),
    EXPRESS("Express",   2.5, 2),
    PRIORITY("Priority", 4.0, 1);

    private final String label;
    private final double multiplier;
    private final int daysDeadline;

    DeliveryType(String label, double multiplier, int daysDeadline) {
        this.label        = label;
        this.multiplier   = multiplier;
        this.daysDeadline = daysDeadline;
    }

    public String getLabel()       { return label; }
    public double getMultiplier()  { return multiplier; }
    public int getDaysDeadline()   { return daysDeadline; }

    @Override
    public String toString() {
        return label + "(x" + multiplier + ", " + daysDeadline + "d)";
    }
}
