package io.github.nullalejandro.sprintmaxxing.item;

import io.github.nullalejandro.sprintmaxxing.Sprintmaxxing;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import javax.naming.Name;

public class ModItems {

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                Registries.ITEM,
                new Identifier(Sprintmaxxing.MOD_ID, Name),
                item
        );
    }
}