package net.acetheeldritchking.aces_spell_utils.items.weapons.maces;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.world.item.ItemStack;

public class MaceStaffItem extends MaceCastingItem {
    public MaceStaffItem(Properties properties) {
        super(properties);
    }

    // For Preset Imbues
    public MaceStaffItem(Properties properties, SkillData... skills) {
        super(properties
                .component(
                        ComponentRegistry.IMBUED_SPELL_CONTAINER,
                        ImbuedContainer.create(false, skills))
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public MaceStaffItem(Properties properties, int slots) {
        super(properties
                .component(
                        ComponentRegistry.IMBUED_SPELL_CONTAINER,
                        ImbuedContainer.create(false, slots))
        );
    }

    public boolean isEnchantable(ItemStack pStack) {
        return true;
    }

    public int getEnchantmentValue(ItemStack stack) {
        return 20;
    }

    public boolean hasCustomRendering() {
        return false;
    }
}
