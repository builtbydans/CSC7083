package raindrops;

public enum DevelopmentLevel {
    UNDEVELOPED,
    PUDDLE,
    STREAM,
    RIVER,
    WATERSHED;

    public String getDisplayName() {
        String name = this.name();
        return name.charAt(0) + name.substring(1).toLowerCase();
    }

    public DevelopmentLevel next() {
        switch (this) {
            case UNDEVELOPED:
                return PUDDLE;
            case PUDDLE:
                return STREAM;
            case STREAM:
                return RIVER;
            case RIVER:
                return WATERSHED;
            default:
                return WATERSHED;
        }
    }

    public boolean isMaxLevel() {
        if (this == WATERSHED) {
            return true;
        } else {
            return false;
        }
    }
}