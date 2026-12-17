package net.MrGise.bricked.content.registry.values;

public class BrickType {
    private final int size;

    public BrickType(int size) {
        if (size <= 0) throw new IllegalArgumentException("Provided BrickType size too small: " + size);
        this.size = size;
    }

    public int size() {
        return this.size;
    }
}
