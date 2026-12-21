package net.acetheeldritchking.aces_spell_utils.items.staves;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.world.item.Item;

public class ImbueableStaffItem extends StaffItem {
    public ImbueableStaffItem(Properties properties) {
        super(properties);
    }

    public ImbueableStaffItem(Properties properties, SkillData... skills) {
        super(properties
                .component(
                        ComponentRegistry.IMBUED_SPELL_CONTAINER,
                        ImbuedContainer.create(false, skills))
                );
    }

    public ImbueableStaffItem(Properties properties, int slots) {
        super(properties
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
}
