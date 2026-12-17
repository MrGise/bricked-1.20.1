package net.MrGise.bricked.content.registry.values;

import net.minecraft.util.collection.DefaultedList;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class Palette {
    protected final DefaultedList<Integer> colors;
    protected final String name;

    public Palette(@NotNull String name, @NotNull Integer... colors) {
        this.name = name;
        this.colors = DefaultedList.ofSize(colors.length);
        this.colors.addAll(List.of(colors));
    }

    public DefaultedList<Integer> getColors() {
        return this.colors;
    }

    public String getName() {
        return this.name;
    }
}
