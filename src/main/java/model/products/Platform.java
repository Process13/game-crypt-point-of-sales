package model.products;

public enum Platform {
    PC("PC"),
    XBOX("Xbox"),
    PLAYSTATION("Playstation");
    private String displayName;
    Platform(String displayName) {
        this.displayName = displayName;
    }
    public String getDisplayName() {
        return displayName;
    }
}
