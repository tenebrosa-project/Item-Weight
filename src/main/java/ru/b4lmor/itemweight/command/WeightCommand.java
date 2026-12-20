package ru.b4lmor.itemweight.command;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import ru.b4lmor.itemweight.Itemweight;
import ru.b4lmor.itemweight.api.LoadInfo;
import ru.b4lmor.itemweight.api.WeightApi;

/** /itemweight - shows your current load (handy for testing). */
@EventBusSubscriber(modid = Itemweight.MODID)
public final class WeightCommand {
    private WeightCommand() {}

    @SubscribeEvent
    public static void onRegister(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("itemweight")
                .executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    LoadInfo info = WeightApi.getLoad(player);
                    ctx.getSource().sendSuccess(() -> Component.translatable(
                            info.overloaded() ? "commands.itemweight.load.overloaded" : "commands.itemweight.load",
                            WeightApi.format(info.weight()), WeightApi.format(info.capacity())), false);
                    return 1;
                }));
    }
}
