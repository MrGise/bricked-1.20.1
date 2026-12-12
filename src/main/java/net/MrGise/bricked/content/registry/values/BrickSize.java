package net.MrGise.bricked.content.registry.values;

public enum BrickSize {
    TINY(1), SMALL(2), MEDIUM(3), LARGE(4);

    private final int value;

    BrickSize(int value) {
        this.value = value;
    }
    public String getName() {
        return this.name().toLowerCase();
    }
    public int getAsInt() {
        return this.value;
    }
}
