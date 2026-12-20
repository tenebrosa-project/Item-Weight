package ru.b4lmor.itemweight.api;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.Event;

/**
 * Posted on {@code NeoForge.EVENT_BUS} after the weight of an entity's inventory/equipment was summed.
 * Use it to add weight stored elsewhere (curios, extra inventories, ...) or to scale the total.
 * Fired on both logical sides.
 */
public class CarriedWeightEvent extends Event {
    private final LivingEntity entity;
    private double weight;

    public CarriedWeightEvent(LivingEntity entity, double weight) {
        this.entity = entity;
        this.weight = weight;
    }

    public LivingEntity getEntity() {
        return entity;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = Math.max(0.0, weight);
    }

    public void addWeight(double extra) {
        setWeight(this.weight + extra);
    }
}
