package level02_03.model;

public enum Category {
    FERNANDO_CARINOSO("Fernando Cariñoso", 30, 70, "Fernet + Coke + 2 ice cubes"),
    FERNANDO_PARETO("Fernando Pareto", 20, 80, "Fernet + Coke + 2 ice cubes"),
    FERNANDO_RASPOSO("Fernando Rasposo", 40, 60, "Fernet + Coke + 2 ice cubes"),
    PRITIADO_FEUDAL("Pritiado Feudal", 45, 55, "Wine + Pritty Lemon + 2 ice cubes");

    private final String displayName;
    private final int fernetPercent;
    private final int mixerPercent;
    private final String mix;

    Category(String displayName, int fernetPercent, int mixerPercent, String mix) {
        this.displayName = displayName;
        this.fernetPercent = fernetPercent;
        this.mixerPercent = mixerPercent;
        this.mix = mix;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return "[" + displayName + "] (" + fernetPercent + "/" + mixerPercent + ") – " + mix;
    }
}
