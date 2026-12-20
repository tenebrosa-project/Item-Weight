package ru.b4lmor.itemweight.api;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;

/**
 * Posted on {@code NeoForge.EVENT_BUS} whenever the weight of ONE item of a stack is computed.
 * Listeners may change it (e.g. a backpack mod adding the weight of its contents).
 * Not cancellable. Fired on both logical sides.
 */
public class ItemWeightEvent extends Event {
    private final ItemStack stack;
    private double unitWeight;

    public ItemWeightEvent(ItemStack stack, double unitWeight) {
        this.stack = stack;
        this.unitWeight = unitWeight;
    }

    public ItemStack getStack() {
        return stack;
    }

    /** Weight of a single item (not multiplied by the stack count). */
    public double getUnitWeight() {
        return unitWeight;
    }

    public void setUnitWeight(double unitWeight) {
        this.unitWeight = Math.max(0.0, unitWeight);
    }
}
