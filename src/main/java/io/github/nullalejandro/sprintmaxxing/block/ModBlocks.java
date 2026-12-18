package io.github.nullalejandro.sprintmaxxing.block;

import io.github.nullalejandro.sprintmaxxing.Sprintmaxxing;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.Instrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block TRACK_BLOCK = register(
            "track_block",
            new TrackBlock(
                    AbstractBlock.Settings.create()
                            .mapColor(MapColor.ORANGE)
                            .instrument(Instrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.2F, 4.0F)
                            .sounds(BlockSoundGroup.NYLIUM)
            )
    );

    public static Block register(String id, Block block) {
        return Registry.register(
                Registries.BLOCK,
                new Identifier(Sprintmaxxing.MOD_ID, id),
                block
        );
    }

    public static final Item TRACK_BLOCK_ITEM = register(ModBlocks.TRACK_BLOCK);

    public static Item register(Block block) {
        return Registry.register(
                Registries.ITEM,
                Registries.BLOCK.getId(block),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        Sprintmaxxing.LOGGER.info("Registering blocks for " + Sprintmaxxing.MOD_ID);
    }
}
