package ru.b4lmor.itemweight.event;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import ru.b4lmor.itemweight.Config;
import ru.b4lmor.itemweight.Itemweight;
import ru.b4lmor.itemweight.api.LoadInfo;
import ru.b4lmor.itemweight.api.LoadUpdateEvent;
import ru.b4lmor.itemweight.api.WeightApi;
import ru.b4lmor.itemweight.registry.ModAttachments;

/** Recomputes player load every few ticks and fires LoadUpdateEvent. Runs on both client and server. */
@EventBusSubscriber(modid = Itemweight.MODID)
public final class LoadTracker {
    private LoadTracker() {}

    public static final class State {
        public boolean overloaded;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.tickCount % Config.checkIntervalTicks() != 0) return;
        if (!WeightApi.hasCapacity(player)) return;

        State state = player.getData(ModAttachments.LOAD_STATE);
        LoadInfo load = WeightApi.getLoad(player);
        boolean was = state.overloaded;
        state.overloaded = load.overloaded();
        NeoForge.EVENT_BUS.post(new LoadUpdateEvent(player, load, was));
    }
}
