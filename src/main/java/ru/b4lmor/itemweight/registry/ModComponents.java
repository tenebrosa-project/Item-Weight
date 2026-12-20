package ru.b4lmor.itemweight.registry;

import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import ru.b4lmor.itemweight.Itemweight;

public final class ModComponents {
    private ModComponents() {}

    public static final DeferredRegister<DataComponentType<?>> COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Itemweight.MODID);

    /** Per-stack override of the weight of ONE item. Example: /give @s apple[itemweight:weight=5.0] */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Double>> WEIGHT = COMPONENTS.register(
            "weight",
            () -> DataComponentType.<Double>builder()
                    .persistent(Codec.doubleRange(0.0, Double.MAX_VALUE))
                    .networkSynchronized(ByteBufCodecs.DOUBLE)
                    .build());
}
