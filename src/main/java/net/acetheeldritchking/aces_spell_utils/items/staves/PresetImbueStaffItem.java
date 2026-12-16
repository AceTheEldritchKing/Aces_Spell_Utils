package net.acetheeldritchking.aces_spell_utils.items.staves;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;

public class PresetImbueStaffItem extends StaffItem {
    public PresetImbueStaffItem(Properties properties) {
        super(properties);
    }

    public static Properties imbued(Properties properties, SkillData... skills)
    {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills));
    }
}
