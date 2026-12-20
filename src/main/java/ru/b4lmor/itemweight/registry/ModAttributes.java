package ru.b4lmor.itemweight.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.b4lmor.itemweight.Itemweight;

public final class ModAttributes {
    private ModAttributes() {}

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, Itemweight.MODID);

    /**
     * Maximum weight an entity can carry before it counts as overloaded.
     * Works with /attribute, attribute modifiers on items, effects, datapacks, etc.
     */
    public static final DeferredHolder<Attribute, Attribute> MAX_CARRY_WEIGHT = ATTRIBUTES.register(
            "max_carry_weight",
            () -> new RangedAttribute("attribute.name.itemweight.max_carry_weight", 100.0, 0.0, 1_000_000.0)
                    .setSyncable(true));

    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        // Players get the attribute by default. Other mods can add it to any other living entity
        // with the same event: event.add(EntityType.X, ModAttributes.MAX_CARRY_WEIGHT)
        event.add(EntityType.PLAYER, MAX_CARRY_WEIGHT);
    }
}
