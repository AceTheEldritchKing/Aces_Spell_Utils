package net.acetheeldritchking.aces_spell_utils.items.curios;

import io.redspace.ironsspellbooks.item.curios.SimpleDescriptiveCurio;
import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.world.item.Item;

public class ImbueableCurioItem extends SimpleDescriptiveCurio {
    // For Preset Imbues
    public ImbueableCurioItem(Properties properties, String slotIdentifier, SkillData... skills) {
        super(properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills)), slotIdentifier);
    }

    // Imbueable w/o needing to have a skill attached to it
    public ImbueableCurioItem(Properties properties, String slotIdentifier, int slots) {
        super(properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, slots)), slotIdentifier);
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
}
