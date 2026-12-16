package net.acetheeldritchking.aces_spell_utils.items.curios;

import io.redspace.ironsspellbooks.item.curios.SimpleDescriptiveCurio;
import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;

public class PresetImbueCurio extends SimpleDescriptiveCurio {
    public PresetImbueCurio(Properties properties, String slotIdentifier) {
        super(properties, slotIdentifier);
    }

    public static Properties imbued(Properties properties, SkillData... skills)
    {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills));
    }
}
