package net.acetheeldritchking.aces_spell_utils.items.staves;

import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.StaffItem;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ImbueableStaffItem extends StaffItem {
    public ImbueableStaffItem(Properties properties) {
        super(properties);
    }

    public static Item.Properties imbuable(Item.Properties properties) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(true, 1));
    }
}
