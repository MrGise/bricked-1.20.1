package net.MrGise.bricked.content.client.screen;

import net.MrGise.bricked.Bricked;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;

public class BrickedMenuTypes {
    public static ScreenHandlerType<BrickStationMenu> BRICK_STATION = create("brick_station",
            new ScreenHandlerType<>(BrickStationMenu::new, FeatureFlags.VANILLA_FEATURES));

    private static <T extends ScreenHandler> ScreenHandlerType<T> create(String name, ScreenHandlerType<T> type) {
        return Registry.register(Registries.SCREEN_HANDLER, Bricked.util.loc().withId(name), type);
    }

    public static void init() {
        HandledScreens.register(BRICK_STATION, BrickStationScreen::new);
    }
}
