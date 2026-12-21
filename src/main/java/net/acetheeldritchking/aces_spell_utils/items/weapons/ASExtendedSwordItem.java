package net.acetheeldritchking.aces_spell_utils.items.weapons;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.item.weapons.IronsWeaponTier;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ASExtendedSwordItem extends SwordItem {
    public ASExtendedSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    // For Preset Imbues
    public ASExtendedSwordItem(Tier pTier, Properties properties, SkillData... skills) {
        super(pTier, properties
                .component(
                        ComponentRegistry.IMBUED_SPELL_CONTAINER,
                        ImbuedContainer.create(false, skills))
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public ASExtendedSwordItem(Tier pTier, Properties properties, int slots) {
        super(pTier, properties
                .component(
                        ComponentRegistry.IMBUED_SPELL_CONTAINER,
                        ImbuedContainer.create(false, slots))
        );
    }

    // For Preset Imbues
    public static Properties imbued(Properties properties, SkillData... skills) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills)
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public static Item.Properties imbuable(Item.Properties properties, int slots) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, slots)
        );
    }

    public static ItemAttributeModifiers createAttributes(IronsWeaponTier pTier) {
        var builder = ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                BASE_ATTACK_DAMAGE_ID, pTier.getAttackDamageBonus(), AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(BASE_ATTACK_SPEED_ID, pTier.getSpeed(), AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND
                );
        for (AttributeContainer holder : pTier.getAdditionalAttributes()) {
            builder.add(holder.attribute(), holder.createModifier(EquipmentSlot.MAINHAND.getName()), EquipmentSlotGroup.MAINHAND);
        }
        return builder.build();
    }
}
