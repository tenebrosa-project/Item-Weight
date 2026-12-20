package ru.b4lmor.itemweight.api;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.Event;

/**
 * Posted on {@code NeoForge.EVENT_BUS} for every player roughly every {@code checkIntervalTicks}
 * (default 10), on BOTH logical sides (check {@code getEntity().level().isClientSide}).
 * This is the main hook for overload debuffs: apply/remove your effect depending on {@link #isOverloaded()},
 * or scale it with {@link #getLoad()}.ratio().
 */
public class LoadUpdateEvent extends Event {
    private final Player entity;
    private final LoadInfo load;
    private final boolean wasOverloaded;

    public LoadUpdateEvent(Player entity, LoadInfo load, boolean wasOverloaded) {
        this.entity = entity;
        this.load = load;
        this.wasOverloaded = wasOverloaded;
    }

    public Player getEntity() {
        return entity;
    }

    public LoadInfo getLoad() {
        return load;
    }

    public boolean wasOverloaded() {
        return wasOverloaded;
    }

    public boolean isOverloaded() {
        return load.overloaded();
    }

    /** True only on the update where the player became overloaded. */
    public boolean startedOverload() {
        return !wasOverloaded && isOverloaded();
    }

    /** True only on the update where the player stopped being overloaded. */
    public boolean stoppedOverload() {
        return wasOverloaded && !isOverloaded();
    }
}
