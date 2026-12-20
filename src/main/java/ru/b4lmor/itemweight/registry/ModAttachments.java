package ru.b4lmor.itemweight.registry;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import ru.b4lmor.itemweight.Itemweight;
import ru.b4lmor.itemweight.event.LoadTracker;

public final class ModAttachments {
    private ModAttachments() {}

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Itemweight.MODID);

    /** Not serialized: runtime-only memory of the last known overload state of a player. */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<LoadTracker.State>> LOAD_STATE =
            ATTACHMENTS.register("load_state", () -> AttachmentType.builder(LoadTracker.State::new).build());
}
