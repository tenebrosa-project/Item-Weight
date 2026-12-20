package ru.b4lmor.itemweight.api;

import java.util.Locale;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import ru.b4lmor.itemweight.Config;
import ru.b4lmor.itemweight.registry.ModAttributes;
import ru.b4lmor.itemweight.registry.ModComponents;
import ru.b4lmor.itemweight.registry.ModDataMaps;

/** Public API of Item Weight. All methods are safe to call on both logical sides. */
public final class WeightApi {
    private WeightApi() {}

    /**
     * Weight of ONE item of this stack. Priority:
     * 1) itemweight:weight component on the stack, 2) item_weight data map, 3) config defaultItemWeight.
     * Then ItemWeightEvent may modify it.
     */
    public static double getUnitWeight(ItemStack stack) {
        if (stack.isEmpty()) return 0.0;
        Double override = stack.get(ModComponents.WEIGHT.get());
        double unit;
        if (override != null) {
            unit = override;
        } else {
            ItemWeightData data = stack.getItemHolder().getData(ModDataMaps.ITEM_WEIGHT);
            unit = data != null ? data.weight() : Config.defaultItemWeight();
        }
        ItemWeightEvent event = new ItemWeightEvent(stack, unit);
        NeoForge.EVENT_BUS.post(event);
        return event.getUnitWeight();
    }

    /** Weight of the whole stack (unit weight * count). */
    public static double getStackWeight(ItemStack stack) {
        return stack.isEmpty() ? 0.0 : getUnitWeight(stack) * stack.getCount();
    }

    /**
     * Total weight carried by an entity. Players: whole inventory (main, armor, offhand).
     * Other living entities: all equipment slots. Then CarriedWeightEvent may add more.
     */
    public static double getCarriedWeight(LivingEntity entity) {
        double total = 0.0;
        if (entity instanceof Player player) {
            Inventory inv = player.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) {
                total += getStackWeight(inv.getItem(i));
            }
        } else {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                total += getStackWeight(entity.getItemBySlot(slot));
            }
        }
        CarriedWeightEvent event = new CarriedWeightEvent(entity, total);
        NeoForge.EVENT_BUS.post(event);
        return event.getWeight();
    }

    /** Whether the entity has the max_carry_weight attribute at all. */
    public static boolean hasCapacity(LivingEntity entity) {
        return entity.getAttributes().hasAttribute(ModAttributes.MAX_CARRY_WEIGHT);
    }

    /** Max carry weight, or {@link Double#POSITIVE_INFINITY} if the entity has no such attribute. */
    public static double getCapacity(LivingEntity entity) {
        return hasCapacity(entity)
                ? entity.getAttributeValue(ModAttributes.MAX_CARRY_WEIGHT)
                : Double.POSITIVE_INFINITY;
    }

    /** Current weight + capacity in one object (computes the weight fresh). */
    public static LoadInfo getLoad(LivingEntity entity) {
        return new LoadInfo(getCarriedWeight(entity), getCapacity(entity));
    }

    /** True if carried weight exceeds capacity. Entities without the attribute are never overloaded. */
    public static boolean isOverloaded(LivingEntity entity) {
        return hasCapacity(entity) && getLoad(entity).overloaded();
    }

    /** Pretty number for UI: two decimals, or the infinity sign. */
    public static String format(double value) {
        return Double.isInfinite(value) ? "\u221e" : String.format(Locale.ROOT, "%.2f", value);
    }
}
