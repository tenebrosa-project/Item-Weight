# Item Weight

A NeoForge 1.21.1 library mod that adds item weight and entity carry capacity, with an API for other mods to react to overload. The mod does not apply any overload debuffs by default.

## Features

- Per-item weight, defined as the weight of one unit (stack weight = unit weight × count).
- Per-entity carry capacity as an attribute (`itemweight:max_carry_weight`).
- Overload detection (`weight > capacity`) with a small API and events for other mods.
- No built-in slowdown or other penalties — other mods decide what overload does.

## Defining item weight

Weight is resolved in this order (first match wins):

1. **Stack component** (highest priority), useful for a specific item stack:
   ```
   /give @s minecraft:apple[itemweight:weight=5.0]
   ```
2. **Data map** (good for defining many items at once). Create a file in your mod or datapack at:
   ```
   data/itemweight/data_maps/item/item_weight.json
   ```
   The folder is `itemweight` (the data map id namespace), not your mod id. Values are per single item; ids and tags (`#`) are both supported. Files from different mods/packs are merged:
   ```json
   {
     "values": {
       "mymod:iron_dagger": 0.8,
       "mymod:steel_sword": 2.5,
       "#mymod:light_loot": 0.1
     }
   }
   ```
   A datapack can override or extend entries; use `"replace": true` only if you intentionally want to replace other sources.
3. **Config default** (`defaultItemWeight`, default `0`) for everything not listed. Items with weight `0` show no tooltip.

## Carry capacity

- Attribute: `itemweight:max_carry_weight` (default `100` for players).
- Change it like any attribute, for example:
  ```
  /attribute @s itemweight:max_carry_weight base set 250
  ```
  or via item/effect attribute modifiers.
- To give the attribute to another mob, add it in `EntityAttributeModificationEvent`:
  ```java
  event.add(EntityType.X, ModAttributes.MAX_CARRY_WEIGHT);
  ```
- An entity without the attribute has infinite capacity and can never be overloaded.

## API

Main entry point: `ru.b4lmor.itemweight.api.WeightApi`.

```java
LoadInfo load = WeightApi.getLoad(player); // weight + capacity
load.overloaded();
load.ratio();   // weight / capacity (Infinity if no capacity)
load.free();    // remaining capacity
load.excess();  // amount over capacity

WeightApi.isOverloaded(entity);
WeightApi.getCarriedWeight(entity);
WeightApi.getCapacity(entity);
WeightApi.getStackWeight(stack); // unit weight * count
WeightApi.getUnitWeight(stack);
```

Weight is calculated the same way on client and server, so no extra syncing is required.

### Events (NeoForge event bus)

| Event | When | Use it for |
|---|---|---|
| `LoadUpdateEvent` | Every `checkIntervalTicks` (default 10) per player, on both sides. | Apply/remove overload effects. Helpers: `startedOverload()`, `stoppedOverload()`, `getLoad().ratio()`. |
| `ItemWeightEvent` | While computing one item's unit weight. | Change an item's weight (e.g. add container contents weight). |
| `CarriedWeightEvent` | After summing inventory weight. | Add weight from other sources (e.g. curios/extra slots). |

`LoadUpdateEvent` is fired for players. For non-player entities, query `WeightApi` yourself.

Example: apply slowness while overloaded (in another mod):

```java
private static final ResourceLocation SLOW_ID =
        ResourceLocation.fromNamespaceAndPath("mymod", "overload_slow");

@SubscribeEvent
public static void onLoad(LoadUpdateEvent e) {
    Player p = e.getEntity();
    AttributeInstance speed = p.getAttribute(Attributes.MOVEMENT_SPEED);
    if (speed == null) return;
    if (e.isOverloaded()) {
        double slow = -Math.min(0.6, (e.getLoad().ratio() - 1.0) * 0.5 + 0.2);
        speed.addOrReplacePermanentModifier(new AttributeModifier(
                SLOW_ID, slow, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    } else if (e.stoppedOverload()) {
        speed.removeModifier(SLOW_ID);
    }
}
```

## Other details

- Player carried weight includes main inventory, armor, and offhand. Container contents (shulker boxes, bundles, backpacks) are not counted automatically; use `ItemWeightEvent`/`CarriedWeightEvent` to add them.
- Item weight tooltip can be toggled with the client config `showTooltip`.
- `/itemweight` shows your current load (and `/itemweight <player>` for operators).

## Building

```bash
./gradlew build
```

Requires Java 21. The built jar is in `build/libs/`.

## License

MIT. See [LICENSE](LICENSE).
