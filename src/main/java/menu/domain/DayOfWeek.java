package menu.domain;

public enum DayOfWeek {
    MONDAY("월"),
    TUESDAY("화"),
    WEDNESDAY("수"),
    THURSDAY("목"),
    FRIDAY("금");

    private final String day;

    DayOfWeek(String day) {
        this.day = day;
    }
}
