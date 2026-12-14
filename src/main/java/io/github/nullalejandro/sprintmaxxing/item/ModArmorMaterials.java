package io.github.nullalejandro.sprintmaxxing.item;

import io.github.nullalejandro.sprintmaxxing.Sprintmaxxing;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;


public enum ModArmorMaterials implements ArmorMaterial {

    SPRINT_SPIKES(15, 2, 12, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, Items.IRON_INGOT);
        private static final int BASE_BOOTS_DURABILITY = 13;

        private final int durabilityMultiplier;
        private final int protection;
        private final int enchantability;
        private final SoundEvent equipSound;
        private final float toughness;
        private final float knockbackResistance;
        private final Item repairItem;

        ModArmorMaterials(int durabilityMultiplier, int protection, int enchantability, SoundEvent equipSound, float toughness, float knockbackResistance, Item repairItem) {
            this.durabilityMultiplier = durabilityMultiplier;
            this.protection = protection;
            this.enchantability = enchantability;
            this.equipSound = equipSound;
            this.toughness = toughness;
            this.knockbackResistance = knockbackResistance;
            this.repairItem = repairItem;
        }

        @Override
        public int getDurability(ArmorItem.Type type) {
            return BASE_BOOTS_DURABILITY * durabilityMultiplier;
        }
        @Override
        public int getProtection(ArmorItem.Type type) {
            return protection;
        }
        @Override
        public int getEnchantability() {
            return enchantability;
        }
        @Override
        public SoundEvent getEquipSound() {
            return equipSound;
        }
        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.ofItems(repairItem);
        }
        @Override
        public String getName() {
            return Sprintmaxxing.MOD_ID + ":" + name().toLowerCase();
        }
        @Override
        public float getToughness() {
            return toughness;
        }
        @Override
        public float getKnockbackResistance() {
            return knockbackResistance;
        }
    }
