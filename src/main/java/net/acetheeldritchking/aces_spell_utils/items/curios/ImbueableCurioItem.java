package net.acetheeldritchking.aces_spell_utils.items.curios;

import io.redspace.ironsspellbooks.item.curios.CurioBaseItem;
import io.redspace.ironsspellbooks.item.curios.SimpleDescriptiveCurio;
import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ImbueableCurioItem extends SimpleDescriptiveCurio {
    public ImbueableCurioItem(Properties properties, String slotIdentifier) {
        super(properties, slotIdentifier);
    }

    public static Item.Properties imbuable(Item.Properties properties) {
        return properties.component(ComponentRegistry.IMBUED_SPELL_CONTAINER, ImbuedContainer.create(true, 1));
    }
}
