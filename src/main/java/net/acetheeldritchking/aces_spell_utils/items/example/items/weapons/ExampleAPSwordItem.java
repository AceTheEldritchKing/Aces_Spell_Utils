package net.acetheeldritchking.aces_spell_utils.items.example.items.weapons;

import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import net.acetheeldritchking.aces_spell_utils.items.weapons.ActiveAndPassiveAbilitySwordItem;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.world.item.Tier;

public class ExampleAPSwordItem extends ActiveAndPassiveAbilitySwordItem {
    public ExampleAPSwordItem() {
        super(
                ASWeaponTiers.EXAMPLE_AP_SWORD,
                new Properties().stacksTo(1).fireResistant().rarity(ASRarities.COSMIC_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASWeaponTiers.EXAMPLE_AP_SWORD)),
                1
        );
    }
    /*public ExampleAPSwordItem() {
        super(
                ASWeaponTiers.EXAMPLE_AP_SWORD,
                new Properties().stacksTo(1).fireResistant().rarity(ASRarities.COSMIC_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASWeaponTiers.EXAMPLE_AP_SWORD))
        );
    }*/

    @Override
    public int getPassiveCooldownTicks() {
        return 10 * 20;
    }

    @Override
    public int getActiveCooldownTicks() {
        return 10 * 20;
    }
}
