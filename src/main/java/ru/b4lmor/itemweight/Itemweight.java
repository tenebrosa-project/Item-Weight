package ru.b4lmor.itemweight;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import ru.b4lmor.itemweight.registry.ModAttachments;
import ru.b4lmor.itemweight.registry.ModAttributes;
import ru.b4lmor.itemweight.registry.ModComponents;
import ru.b4lmor.itemweight.registry.ModDataMaps;

@Mod(Itemweight.MODID)
public class Itemweight {
    public static final String MODID = "itemweight";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Itemweight(IEventBus modEventBus, ModContainer modContainer) {
        ModAttributes.ATTRIBUTES.register(modEventBus);
        ModComponents.COMPONENTS.register(modEventBus);
        ModAttachments.ATTACHMENTS.register(modEventBus);

        modEventBus.addListener(ModAttributes::onAttributeModification);
        modEventBus.addListener(ModDataMaps::onRegister);

        // SERVER config is per-world and synced to clients, so client and server agree on the numbers.
        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SERVER_SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.CLIENT_SPEC);
    }
}
