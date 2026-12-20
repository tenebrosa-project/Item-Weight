package ru.b4lmor.itemweight;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private Config() {}

    private static final ModConfigSpec.Builder SERVER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.DoubleValue DEFAULT_ITEM_WEIGHT = SERVER
            .comment("Weight of one item that has neither an itemweight:weight component nor a data map entry.")
            .defineInRange("defaultItemWeight", 0.0, 0.0, 1_000_000.0);

    private static final ModConfigSpec.IntValue CHECK_INTERVAL = SERVER
            .comment("How often (in ticks) the load of each player is recalculated and LoadUpdateEvent is fired.")
            .defineInRange("checkIntervalTicks", 10, 1, 200);

    public static final ModConfigSpec SERVER_SPEC = SERVER.build();

    private static final ModConfigSpec.Builder CLIENT = new ModConfigSpec.Builder();

    private static final ModConfigSpec.BooleanValue SHOW_TOOLTIP = CLIENT
            .comment("Show item weight in tooltips.")
            .define("showTooltip", true);

    public static final ModConfigSpec CLIENT_SPEC = CLIENT.build();

    public static double defaultItemWeight() {
        return SERVER_SPEC.isLoaded() ? DEFAULT_ITEM_WEIGHT.get() : 0.0;
    }

    public static int checkIntervalTicks() {
        return SERVER_SPEC.isLoaded() ? CHECK_INTERVAL.get() : 10;
    }

    public static boolean showTooltip() {
        return !CLIENT_SPEC.isLoaded() || SHOW_TOOLTIP.get();
    }
}
