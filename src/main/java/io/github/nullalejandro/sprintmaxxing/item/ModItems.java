package io.github.nullalejandro.sprintmaxxing.item;

import io.github.nullalejandro.sprintmaxxing.Sprintmaxxing;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                Registries.ITEM,
                new Identifier(Sprintmaxxing.MOD_ID, name),
                item
        );
    }
    public static final Item SPRINT_SPIKES = registerItem(
            "sprint_spikes",
            new SprintSpikesItem(ModArmorMaterials.SPRINT_SPIKES, new FabricItemSettings().maxCount(1))
    );
    public static void registerModItems() {
        Sprintmaxxing.LOGGER.info("Registering items for " + Sprintmaxxing.MOD_ID);
    }
}