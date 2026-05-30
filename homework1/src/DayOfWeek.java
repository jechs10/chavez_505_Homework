public enum DayOfWeek {
    MONDAY("Понедельник", false),
    TUESDAY("Вторник", false),
    WEDNESDAY("Среда", false),
    THURSDAY("Четверг", false),
    FRIDAY("Пятница", false),
    SATURDAY("Суббота", true),
    SUNDAY("Воскресенье", true);

    private final String russianName;
    private final boolean isWeekend;

    DayOfWeek(String russianName, boolean isWeekend) {
        this.russianName = russianName;
        this.isWeekend = isWeekend;
    }

    public String getRussianName() {
        return russianName;
    }

    public boolean isWeekend() {
        return isWeekend;
    }

    public boolean isWorkday() {
        return !isWeekend;
    }

    public DayOfWeek next() {
        DayOfWeek[] values = DayOfWeek.values();
        return values[(this.ordinal() + 1) % values.length];
    }

    public DayOfWeek previous() {
        DayOfWeek[] values = DayOfWeek.values();
        return values[(this.ordinal() - 1 + values.length) % values.length];
    }

    public int daysUntil(DayOfWeek target) {
        int diff = target.ordinal() - this.ordinal();
        return diff >= 0 ? diff : diff + 7;
    }

    public static DayOfWeek fromRussianName(String name) {
        for (DayOfWeek day : values()) {
            if (day.russianName.equalsIgnoreCase(name)) {
                return day;
            }
        }
        throw new IllegalArgumentException("Неизвестный день: " + name);
    }

    @Override
    public String toString() {
        return russianName + (isWeekend ? " (выходной)" : " (рабочий)");
    }
}
