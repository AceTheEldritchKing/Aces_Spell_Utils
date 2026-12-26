package net.acetheeldritchking.aces_spell_utils.items.example.items.armor;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ImbuableExtendedGeoArmorItem extends ExtendedGeoArmorItem {
    // Just an example if someone wants to use this or make their own imbuable armor class
    public ImbuableExtendedGeoArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type, Item.Properties properties, AttributeContainer... attributeContainers) {
        super(
                material,
                type,
                properties,
                attributeContainers
        );
    }

    // For Preset Imbues
    public static Item.Properties imbued(Properties properties, SkillData... skills) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(true, skills)
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public static Item.Properties imbuable(Item.Properties properties, int slots) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(true, slots)
        );
    }
}
