package ru.b4lmor.itemweight.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;
import ru.b4lmor.itemweight.Itemweight;
import ru.b4lmor.itemweight.api.ItemWeightData;

public final class ModDataMaps {
    private ModDataMaps() {}

    /**
     * Datapack-driven item weights: data/itemweight/data_maps/item/item_weight.json
     * <pre>{ "values": { "minecraft:apple": 0.2, "#minecraft:logs": { "weight": 4.0 } } }</pre>
     */
    public static final DataMapType<Item, ItemWeightData> ITEM_WEIGHT = DataMapType
            .builder(ResourceLocation.fromNamespaceAndPath(Itemweight.MODID, "item_weight"),
                    Registries.ITEM, ItemWeightData.CODEC)
            .synced(ItemWeightData.CODEC, false)
            .build();

    public static void onRegister(RegisterDataMapTypesEvent event) {
        event.register(ITEM_WEIGHT);
    }
}
