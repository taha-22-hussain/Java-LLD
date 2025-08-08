package fan;

public enum FanSpeed {
    speed,

    OFF,
    LOW,
    MEDIUM,
    HIGH;

    public FanSpeed increase() {
        return switch (this) {
            case OFF -> LOW;
            case LOW -> MEDIUM;
            case MEDIUM -> HIGH;
            default -> null;
        };
    }
    public FanSpeed decrease() {
        return switch (this) {
            case HIGH -> MEDIUM;
            case MEDIUM -> LOW;
            case LOW -> OFF;
            default -> null;
        };
    }
}