package io.github.nullalejandro.sprintmaxxing.item;

import com.google.common.collect.Multimap;
import net.minecraft.item.ArmorItem;
import java.util.UUID;
import com.google.common.collect.ImmutableMultimap;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ArmorMaterial;

public class SprintSpikesItem extends ArmorItem {

    private static final UUID SPIKES_MODIFIER_UUID =
            UUID.fromString("fdfd9b05-c3c2-480a-a102-75eab402edcf");
    private static final double SPIKES_SPEED_BOOST = 0.015;

    private final Multimap<EntityAttribute, EntityAttributeModifier> equippedModifiers;

        public SprintSpikesItem(ArmorMaterial material, Settings settings) {
            super(material, Type.BOOTS, settings);
            ImmutableMultimap.Builder<EntityAttribute, EntityAttributeModifier> builder = ImmutableMultimap.builder();
            builder.putAll(super.getAttributeModifiers(EquipmentSlot.FEET));
            builder.put(
                    EntityAttributes.GENERIC_MOVEMENT_SPEED,
                    new EntityAttributeModifier(
                            SPIKES_MODIFIER_UUID,
                            "Sprint Spikes Speed Boost",
                            SPIKES_SPEED_BOOST,
                            EntityAttributeModifier.Operation.ADDITION

                    )
            );
            this.equippedModifiers = builder.build();
        }
        @Override
        public Multimap<EntityAttribute, EntityAttributeModifier> getAttributeModifiers(EquipmentSlot slot) {
            return slot == EquipmentSlot.FEET ? equippedModifiers : super.getAttributeModifiers(slot);
        }
    }
