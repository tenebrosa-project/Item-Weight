package ru.b4lmor.itemweight.client;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import ru.b4lmor.itemweight.Config;
import ru.b4lmor.itemweight.Itemweight;
import ru.b4lmor.itemweight.api.WeightApi;

@EventBusSubscriber(modid = Itemweight.MODID, value = Dist.CLIENT)
public final class TooltipHandler {
    private TooltipHandler() {}

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        if (!Config.showTooltip()) return;
        ItemStack stack = event.getItemStack();
        double unit = WeightApi.getUnitWeight(stack);
        if (unit <= 0.0) return;

        Component line = stack.getCount() > 1
                ? Component.translatable("tooltip.itemweight.weight_stack",
                        WeightApi.format(unit), WeightApi.format(unit * stack.getCount()))
                : Component.translatable("tooltip.itemweight.weight", WeightApi.format(unit));
        event.getToolTip().add(line.copy().withStyle(ChatFormatting.GRAY));
    }
}
