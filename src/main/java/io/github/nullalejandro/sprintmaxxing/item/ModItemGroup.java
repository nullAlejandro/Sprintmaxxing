package io.github.nullalejandro.sprintmaxxing.item;

import io.github.nullalejandro.sprintmaxxing.Sprintmaxxing;
import io.github.nullalejandro.sprintmaxxing.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroup {

    public static final RegistryKey<ItemGroup> SPRINTMAXXING = register("sprintmaxxing");

    private static RegistryKey<ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(Sprintmaxxing.MOD_ID,id));
    }

    public static ItemGroup registerAndGetDefault(Registry<ItemGroup> registry) {
        return Registry.register(
                registry,
                SPRINTMAXXING,
                FabricItemGroup.builder()
                        .displayName(Text.translatable("itemGroup.sprintmaxxing"))
                        .icon(() -> new ItemStack(ModItems.SPRINT_SPIKES))
                        .entries((displayContext, entries) -> {
                            entries.add(ModItems.SPRINT_SPIKES);
                            entries.add(ModBlocks.TRACK_BLOCK_ITEM);
                        })
                        .build()
        );
    }
    public static void registerModItemGroup() {
        Sprintmaxxing.LOGGER.info("Registering Item Groups for " + Sprintmaxxing.MOD_ID);
        registerAndGetDefault(Registries.ITEM_GROUP);
    }
}
